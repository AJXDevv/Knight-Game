import greenfoot.*;

/** All screens share one background music track. */
public abstract class GameWorld extends World {
    private static GreenfootSound music = new GreenfootSound("background.mp3");

    public GameWorld() {
        super(960, 600, 1);
    }

    public void act() {
        if (!music.isPlaying()) {
            music.setVolume(25);
            music.playLoop();
        }
    }

    public void started() {
        music.setVolume(25);
        music.playLoop();
    }

    public void stopped() {
        music.pause();
    }
}
