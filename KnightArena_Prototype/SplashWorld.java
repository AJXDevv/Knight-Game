import greenfoot.*;

/** Displays the course and team for three seconds. */
public class SplashWorld extends GameWorld {
    private long startTime = 0;

    public SplashWorld() {
        super();
        GreenfootImage background = new GreenfootImage(960, 600);
        background.setColor(new Color(248, 248, 248));
        background.fill();
        GreenfootImage logo = new GreenfootImage("vanier_logo.png");
        int height = logo.getHeight() * 360 / logo.getWidth();
        logo.scale(360, height);
        background.drawImage(logo, 300, 145 - height / 2);
        background.setColor(new Color(190, 35, 55));
        background.fillRect(180, 265, 600, 3);
        setBackground(background);
        Color dark = new Color(35, 40, 48);
        addObject(new TextLabel("GAME PROGRAMMING 1", 38, dark), 480, 307);
        addObject(new TextLabel("420-141-VA", 22, dark), 480, 352);
        addObject(new TextLabel("KNIGHT ARENA", 36, dark), 480, 414);
        addObject(new TextLabel("Anthony Perry & Jawad Alkhawam", 25, dark), 480, 478);
    }

    public void act() {
        super.act();
        if (startTime == 0) {
            startTime = System.currentTimeMillis();
        }
        if (System.currentTimeMillis() - startTime >= 3000) {
            Greenfoot.setWorld(new MenuWorld());
        }
    }

    public void stopped() {
        super.stopped();
        startTime = 0;
    }
}
