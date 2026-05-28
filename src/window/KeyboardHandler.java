package window;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class KeyboardHandler extends KeyAdapter
{

    private Window window;
    public KeyboardHandler(Window window)
    {
        this.window = window;
    }

    @Override
    public void keyPressed(KeyEvent e)
    {
        var keyCode = e.getKeyCode();
        if (keyCode > KeyEvent.VK_0 && keyCode <= KeyEvent.VK_9)
        {
            int valueToSet = 9 - (KeyEvent.VK_9 - keyCode);
            this.window.currentTileValue = valueToSet;
            this.window.repaint();
        }
    }
}
