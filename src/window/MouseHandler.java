package window;

import Tiles.Tile;
import Tiles.TileState;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;

public class MouseHandler implements MouseListener
{
    List<List<Tile>> tiles;
    Window window;
    public MouseHandler(List<List<Tile>> tiles, Window window)
    {
        this.tiles = tiles;
        this.window = window;
    }

    @Override
    public void mouseClicked(MouseEvent e)
    {
        for (List<Tile> row : this.tiles)
        {
            for (Tile tile : row)
            {
                if (Tile.isPointInsideTile(e.getX(), e.getY(), tile))
                {

                    if (tile.getState() == TileState.LOCKED)
                    {
                        return;
                    }
                    int buttonType = e.getButton();
                    int valueToSet = this.window.currentTileValue;

                    if (buttonType == MouseEvent.BUTTON1)   // left click
                    {
                        if (tile.getState() == TileState.EMPTY)
                        {
                            tile.setState(TileState.FILLED);
                        }
                    }
                    else if (buttonType == MouseEvent.BUTTON3) // right click
                    {
                        valueToSet = -1;
                        if (tile.getState() == TileState.FILLED)
                        {
                            tile.setState(TileState.EMPTY);
                        }
                    }
                    tile.setValue(valueToSet);
                    this.window.repaint();
                }
            }
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {}
    @Override
    public void mouseReleased(MouseEvent e) {}
    @Override
    public void mouseEntered(MouseEvent e) {}
    @Override
    public void mouseExited(MouseEvent e) {}
}
