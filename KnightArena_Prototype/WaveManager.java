import greenfoot.*;

public class WaveManager {
    public static final int TOTAL_WAVES = 7;
    private int[] enemyCounts = {8, 10, 12, 14, 16, 20, 24};

    public int getEnemyCount(int wave) {
        return enemyCounts[wave - 1];
    }

    public Enemy createEnemy(int wave) {
        if (wave >= 3 && Greenfoot.getRandomNumber(100) < 25 + (wave - 3) * 5) {
            return new FastEnemy();
        }
        return new BasicEnemy();
    }
}
