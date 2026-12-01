import greenfoot.*;

public class EndWorld extends World {
    public EndWorld(boolean victory, int score, int wavesCleared, int defeated) {
        super(960, 600, 1);
        GreenfootImage bg = new GreenfootImage("arena_bg.png");
        bg.setColor(new Color(0, 0, 0, 175));
        bg.fillRect(0, 0, 960, 600);
        setBackground(bg);
        String title = "GAME OVER";
        Color color = new Color(237, 128, 125);
        if (victory) {
            title = "ARENA CHAMPION!";
            color = new Color(244, 210, 143);
        }
        addObject(new TextLabel(title, 54, color), 480, 130);
        addObject(new TextLabel("FINAL SCORE: " + score, 30, Color.WHITE), 480, 230);
        addObject(new TextLabel("WAVES CLEARED: " + wavesCleared + " / " + WaveManager.TOTAL_WAVES, 24, Color.WHITE), 480, 280);
        addObject(new TextLabel("ENEMIES DEFEATED: " + defeated, 24, Color.WHITE), 480, 330);
        addObject(new MenuButton("again"), 480, 420);
        addObject(new MenuButton("menu"), 480, 495);
    }
}
