import greenfoot.*;

public class MenuWorld extends GameWorld {
    public MenuWorld() {
        super();
        GreenfootImage bg = new GreenfootImage("arena_bg.png");
        bg.setColor(new Color(0, 0, 0, 175));
        bg.fillRect(0, 0, 960, 600);
        bg.setColor(new Color(244, 210, 143));
        bg.drawRect(70, 65, 820, 470);
        setBackground(bg);
        addObject(new TextLabel("KNIGHT ARENA", 72, new Color(244, 210, 143)), 480, 142);
        addObject(new TextLabel("SURVIVE THE WAVES. PROVE YOUR STRENGTH.", 23, Color.WHITE), 480, 211);
        addObject(new MenuButton("play"), 480, 310);
        addObject(new MenuButton("how"), 480, 390);
        addObject(new TextLabel("WASD / ARROWS to move     SPACE to attack", 22, Color.WHITE), 480, 495);
    }
}
