import greenfoot.*;
import java.util.List;

public class ArenaWorld extends World {
    private Knight knight;
    private int wave = 0;
    private int score = 0;
    private int defeated = 0;
    private int remaining = 0;
    private int spawnTimer = 0;
    private int betweenWaves = 120;
    private int messageTimer = 0;
    private TextLabel waveLabel;
    private boolean finished = false;
    private WaveManager waves = new WaveManager();

    public ArenaWorld() {
        super(960, 600, 1);
        setBackground("arena_bg.png");
        setPaintOrder(Hud.class, TextLabel.class, Slash.class, Projectile.class, Knight.class, Enemy.class, Obstacle.class);
        addObject(new Obstacle("pillar.png", 23, 23), 250, 200);
        addObject(new Obstacle("pillar.png", 23, 23), 710, 402);
        addObject(new Obstacle("crate.png", 23, 20), 738, 216);
        addObject(new Obstacle("crate.png", 23, 20), 228, 427);
        addObject(new Obstacle("barrel.png", 19, 18), 461, 177);
        addObject(new Obstacle("barrel.png", 19, 18), 577, 464);
        knight = new Knight();
        addObject(knight, 480, 319);
        addObject(new Hud(), 480, 43);
        startNextWave();
    }

    public void act() {
        if (finished) {
            return;
        }
        if (messageTimer > 0) {
            messageTimer--;
            if (messageTimer == 0 && waveLabel != null) {
                removeObject(waveLabel);
                waveLabel = null;
            }
        }
        if (remaining > 0) {
            spawnTimer--;
            if (spawnTimer <= 0) {
                spawnEnemy();
                remaining--;
                spawnTimer = 60;
            }
            return;
        }
        if (!getObjects(Enemy.class).isEmpty()) {
            betweenWaves = 120;
            return;
        }
        removeObjects(getObjects(Projectile.class));
        betweenWaves--;
        if (betweenWaves <= 0) {
            if (wave == WaveManager.TOTAL_WAVES) {
                finish(true);
            } else {
                startNextWave();
            }
        }
    }

    private void startNextWave() {
        wave++;
        if (wave > 1) {
            knight.recover();
        }
        remaining = waves.getEnemyCount(wave);
        spawnTimer = 65;
        betweenWaves = 120;
        String message = "WAVE " + wave;
        if (wave > 1) {
            message += " - HEALTH RECOVERED";
        }
        if (wave == 6) {
            knight.upgrade();
            message = "UPGRADE: FULL HEALTH + DOUBLE DAMAGE";
        } else if (wave == 10) {
            message = "FINAL WAVE - ARENA CHAMPION";
        }
        if (waveLabel != null) {
            removeObject(waveLabel);
        }
        waveLabel = new TextLabel(message, 28, new Color(250, 223, 164));
        addObject(waveLabel, 480, 110);
        messageTimer = 125;
    }

    private void spawnEnemy() {
        // Try a random position away from the knight and obstacles.
        for (int tries = 0; tries < 50; tries++) {
            int x = 110 + Greenfoot.getRandomNumber(740);
            int y = 140 + Greenfoot.getRandomNumber(350);
            int dx = x - knight.getX();
            int dy = y - knight.getY();
            if (dx * dx + dy * dy > 175 * 175 && canOccupy(x, y, 24)) {
                addObject(waves.createEnemy(wave, remaining), x, y);
                return;
            }
        }
        // Choose the opposite side if random placement fails.
        int x = 115;
        if (knight.getX() < 480) {
            x = 845;
        }
        addObject(waves.createEnemy(wave, remaining), x, 320);
    }

    public boolean canOccupy(double x, double y, int radius) {
        if (x < 75 + radius || x > 885 - radius || y < 104 + radius || y > 530 - radius) {
            return false;
        }
        for (Obstacle obstacle : getObjects(Obstacle.class)) {
            if (Math.abs(x - obstacle.getX()) < obstacle.getHalfWidth() + radius
                && Math.abs(y - obstacle.getY()) < obstacle.getHalfHeight() + radius) {
                return false;
            }
        }
        return true;
    }

    private boolean inSwordRange(int x, int y, double faceX, double faceY, Actor target) {
        double dx = target.getX() - x;
        double dy = target.getY() - y;
        double distance = Math.sqrt(dx * dx + dy * dy);
        if (distance > 105) {
            return false;
        }
        if (distance <= 1) {
            return true;
        }
        return (dx * faceX + dy * faceY) / distance >= -0.50;
    }

    public void hitEnemies(int x, int y, double faceX, double faceY, int damage) {
        for (Enemy enemy : getObjects(Enemy.class)) {
            if (inSwordRange(x, y, faceX, faceY, enemy)) {
                enemy.takeHit(damage);
            }
        }
        for (Projectile shot : getObjects(Projectile.class)) {
            if (inSwordRange(x, y, faceX, faceY, shot)) {
                shot.deflect();
            }
        }
    }

    public void enemyDefeated(Enemy enemy) {
        score += enemy.getPoints();
        defeated++;
        removeObject(enemy);
    }

    public void finish(boolean victory) {
        if (finished) {
            return;
        }
        finished = true;
        int cleared = wave - 1;
        if (victory) {
            cleared = wave;
            Greenfoot.playSound("win.wav");
        }
        Greenfoot.setWorld(new EndWorld(victory, score, cleared, defeated));
    }

    public Knight getKnight() { return knight; }
    public int getScore() { return score; }
    public int getWave() { return wave; }
    public int getEnemiesLeft() { return remaining + getObjects(Enemy.class).size(); }
}
