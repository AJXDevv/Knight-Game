import greenfoot.*;

public class WaveManager {
    public static final int TOTAL_WAVES = 10;

    public int getEnemyCount(int wave) {
        if (wave == TOTAL_WAVES) {
            return 9;
        }
        return 2 + wave * 2;
    }

    public Enemy createEnemy(int wave, int remaining) {
        if (wave == TOTAL_WAVES && remaining == getEnemyCount(wave)) {
            return new BossEnemy();
        }
        int chance = Greenfoot.getRandomNumber(100);
        if (wave >= 6 && (remaining == getEnemyCount(wave) || chance < 25)) {
            return new MageEnemy();
        }
        if (wave >= 6 && chance < 55) {
            return new FastEnemy();
        }
        if (wave >= 3 && wave < 6 && chance < 25 + 5 * (wave - 3)) {
            return new FastEnemy();
        }
        return new BasicEnemy();
    }
}
