package window;

import Tiles.Tile;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class Window extends JFrame
{
    private int windowWidth;
    private int windowHeight;
    private Color backgroundColor;
    private List<List<Tile>> tiles;

    private static int rowCount = 9;
    private static int colCount = 9;

    public Window(String windowTitle)
    {
        super(windowTitle);
        this.windowWidth = 800;
        this.windowHeight = 800;
        this.backgroundColor = new Color(24, 24, 24);
    }


    public void setTiles()
    {
        this.tiles = new ArrayList<>();
        int xOffset = (this.windowWidth - Window.colCount * 80) / 2;
        int yOffset = (this.windowHeight - Window.rowCount * 80) / 2;
        for (int j = 0; j < 9; j ++)
        {
           List<Tile> tiles = new ArrayList<>();
           for (int i = 0; i < 9; i++)
           {
                tiles.add(new Tile(i * Tile.defaultTileSize + xOffset, j * Tile.defaultTileSize + yOffset));
           }
           this.tiles.add(tiles);
        }
    }

    public void start()
    {
        this.setSize(this.windowWidth, this.windowHeight);
        this.setBackground(this.backgroundColor);
        this.setVisible(true);
        this.setResizable(false);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setTiles();
    }
    public void paint(Graphics g)
    {
        g.setColor(this.backgroundColor);
        super.paint(g);
        for (List<Tile> rows : this.tiles)
        {
            for (Tile tile : rows)
            {
                Rectangle rect = new Rectangle(tile.xCord, tile.yCord, Tile.defaultTileSize, Tile.defaultTileSize);
                g.setColor(Color.LIGHT_GRAY);
                g.fillRect(rect.x, rect.y, rect.width, rect.height);

                g.setColor(Color.BLACK);
                g.drawRect(rect.x, rect.y, rect.width, rect.height);
            }
        }
    }
}
