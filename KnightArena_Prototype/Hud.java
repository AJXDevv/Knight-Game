import greenfoot.*;

public class Hud extends Actor {
    private int oldHealth = -1;
    private int oldWave = -1;
    private int oldScore = -1;
    private int oldLeft = -1;

    public Hud() {
        setImage(new GreenfootImage(960, 86));
    }

    public void act() {
        if (!(getWorld() instanceof ArenaWorld)) {
            return;
        }
        ArenaWorld world = (ArenaWorld) getWorld();
        int health = world.getKnight().getHealth();
        int wave = world.getWave();
        int score = world.getScore();
        int left = world.getEnemiesLeft();
        if (health == oldHealth && wave == oldWave && score == oldScore && left == oldLeft) {
            return;
        }
        oldHealth = health;
        oldWave = wave;
        oldScore = score;
        oldLeft = left;
        GreenfootImage image = new GreenfootImage(960, 86);
        Color gold = new Color(244, 210, 143);
        Color clear = new Color(0, 0, 0, 0);
        image.setColor(new Color(18, 25, 34));
        image.fillRect(0, 0, 960, 86);
        image.setColor(gold);
        image.fillRect(0, 83, 960, 3);
        image.drawImage(new GreenfootImage("HEALTH", 18, gold, clear), 30, 10);
        for (int i = 0; i < 5; i++) {
            if (i < health) {
                image.setColor(new Color(215, 75, 78));
            } else {
                image.setColor(new Color(65, 50, 57));
            }
            image.fillRect(30 + i * 35, 38, 29, 20);
        }
        image.drawImage(new GreenfootImage("WAVE " + wave + " / " + WaveManager.TOTAL_WAVES, 25, gold, clear), 365, 8);
        image.drawImage(new GreenfootImage("ENEMIES LEFT: " + left, 18, Color.WHITE, clear), 365, 44);
        image.drawImage(new GreenfootImage("SCORE " + score, 23, gold, clear), 700, 10);
        String sword = "SWORD LEVEL 1";
        if (wave >= 6) {
            sword = "SWORD LEVEL 2";
        }
        image.drawImage(new GreenfootImage(sword, 18, Color.WHITE, clear), 700, 45);
        setImage(image);
    }
}
