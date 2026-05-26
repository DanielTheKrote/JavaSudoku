package window;

import javax.swing.*;
import java.awt.*;

public class Window
{
    private JFrame frame;
    private int windowWidth;
    private int windowHeight;
    private Color backgroundColor;

    public Window()
    {
        this.frame = new JFrame("Sudoku");
        this.windowWidth = 800;
        this.windowHeight = 800;
        this.backgroundColor = new Color(24, 24, 24);
    }

    public void start()
    {
        this.frame.setSize(this.windowWidth, this.windowHeight);
        this.frame.setBackground(this.backgroundColor);
        this.frame.setVisible(true);
        this.frame.setResizable(false);
        this.frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }
}
