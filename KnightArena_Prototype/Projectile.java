import greenfoot.*;

public class Projectile extends Actor {
    private boolean reflected = false;
    private int life = 160;

    public Projectile() {
        drawShot(new Color(180, 100, 255));
    }

    public void act() {
        if (!(getWorld() instanceof ArenaWorld)) {
            return;
        }
        ArenaWorld arena = (ArenaWorld) getWorld();
        move(5);
        life--;
        if (life <= 0 || !arena.canOccupy(getX(), getY(), 4)) {
            arena.removeObject(this);
            return;
        }
        if (reflected) {
            Enemy enemy = (Enemy) getOneIntersectingObject(Enemy.class);
            if (enemy != null) {
                enemy.takeHit(2);
                arena.removeObject(this);
            }
        } else {
            Knight knight = (Knight) getOneIntersectingObject(Knight.class);
            if (knight != null) {
                knight.hurt();
                arena.removeObject(this);
            }
        }
    }

    public void deflect() {
        if (!reflected) {
            reflected = true;
            turn(180);
            life = 160;
            drawShot(new Color(115, 245, 210));
        }
    }

    private void drawShot(Color color) {
        GreenfootImage image = new GreenfootImage(14, 14);
        image.setColor(color);
        image.fillOval(0, 0, 14, 14);
        image.setColor(Color.WHITE);
        image.fillOval(4, 4, 6, 6);
        setImage(image);
    }
}
