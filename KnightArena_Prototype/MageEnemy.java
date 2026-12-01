import greenfoot.*;

public class MageEnemy extends Enemy {
    private int shootTimer = 50;

    public MageEnemy() {
        super("enemy_fast.png", 2, 1.15, 200);
        GreenfootImage image = new GreenfootImage(34, 34);
        image.setColor(new Color(76, 45, 130));
        image.fillOval(2, 2, 30, 30);
        image.setColor(new Color(180, 130, 255));
        image.drawOval(2, 2, 29, 29);
        image.setColor(Color.WHITE);
        image.fillRect(10, 12, 4, 4);
        image.fillRect(20, 12, 4, 4);
        image.setColor(new Color(236, 194, 85));
        image.fillRect(27, 7, 3, 23);
        image.fillOval(24, 3, 9, 9);
        setImage(image);
    }

    protected void move(ArenaWorld arena, Knight knight) {
        int dx = knight.getX() - getX();
        int dy = knight.getY() - getY();
        if (dx * dx + dy * dy > 190 * 190) {
            super.move(arena, knight);
        }
        shootTimer--;
        if (shootTimer <= 0) {
            Projectile shot = new Projectile();
            arena.addObject(shot, getX(), getY());
            shot.turnTowards(knight.getX(), knight.getY());
            shootTimer = 165;
        }
    }
}
