import greenfoot.*;

public class BossEnemy extends Enemy {
    private int shootTimer = 85;

    public BossEnemy() {
        super("enemy.png", 18, 1.05, 1000);
        GreenfootImage image = new GreenfootImage("enemy.png");
        image.scale(46, 46);
        image.setColor(new Color(250, 205, 90));
        image.drawRect(1, 1, 43, 43);
        image.fillRect(10, 1, 26, 5);
        setImage(image);
    }

    protected void move(ArenaWorld arena, Knight knight) {
        super.move(arena, knight);
        shootTimer--;
        if (shootTimer <= 0) {
            for (int i = -1; i <= 1; i++) {
                Projectile shot = new Projectile();
                arena.addObject(shot, getX(), getY());
                shot.turnTowards(knight.getX(), knight.getY());
                shot.turn(i * 20);
            }
            shootTimer = 110;
        }
    }
}
