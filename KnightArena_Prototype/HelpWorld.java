import greenfoot.*;

public class HelpWorld extends GameWorld {
    public HelpWorld() {
        super();
        GreenfootImage bg = new GreenfootImage("arena_bg.png");
        bg.setColor(new Color(0, 0, 0, 175));
        bg.fillRect(0, 0, 960, 600);
        setBackground(bg);
        addObject(new TextLabel("HOW TO PLAY", 52, new Color(244, 210, 143)), 480, 90);
        String[] lines = {
            "MOVE: WASD or arrow keys.",
            "ATTACK: Press SPACE to swing your sword.",
            "DODGE: Keep moving to avoid enemies.",
            "RECOVER: Regain up to 3 health after each wave.",
            "SURVIVE: Defeat all 7 waves to win."
        };
        for (int i = 0; i < lines.length; i++) {
            addObject(new TextLabel(lines[i], 24, Color.WHITE), 480, 155 + i * 49);
        }
        addObject(new MenuButton("back"), 480, 500);
    }
}
