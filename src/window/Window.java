package window;

import javax.swing.*;
import java.awt.*;

public class Window extends JFrame
{
    private int windowWidth;
    private int windowHeight;
    private Color backgroundColor;

    public Window(String windowTitle)
    {
        super(windowTitle);
        this.windowWidth = 800;
        this.windowHeight = 800;
        this.backgroundColor = new Color(24, 24, 24);
    }

    public void start()
    {
        this.setSize(this.windowWidth, this.windowHeight);
        this.setBackground(this.backgroundColor);
        this.setVisible(true);
        this.setResizable(false);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }
    public void paint(Graphics g)
    {
       super.paint(g);

       g.drawRect(50, 50, 50, 50);

    }
}
