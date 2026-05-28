package window;

import Tiles.Tile;
import Tiles.TileList;
import Tiles.TileState;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class Window extends JFrame
{
    private Color backgroundColor;
    private List<List<Tile>> tiles;
    private Font defaultFont ;

    public static int windowWidth;
    public static int windowHeight;
    public static int rowCount = 9;
    public static int colCount = 9;
    private static int defaultFontSize = 64;

    public int currentTileValue = 1;



    public Window(String windowTitle)
    {
        super(windowTitle);
        this.windowWidth = 900;
        this.windowHeight = 900;
        this.backgroundColor = new Color(24, 24, 24);

        this.defaultFont = new Font("Courier", Font.BOLD, Window.defaultFontSize);
    }


    public void setTiles()
    {
        this.tiles = TileList.generateTiles();
    }

    public void start()
    {
        this.setSize(this.windowWidth, this.windowHeight);
        this.setBackground(this.backgroundColor);
        this.setVisible(true);
        this.setResizable(false);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setTiles();
        this.setMouseListener();
        this.setKeyboardHandler();
    }


    public void setMouseListener()
    {

        this.addMouseListener(new MouseHandler(this.tiles, this));
    }

    public void setKeyboardHandler()
    {
       this.addKeyListener(new KeyboardHandler(this));
    }

    public void paint(Graphics graphics)
    {
        Graphics2D g = (Graphics2D) graphics;
        g.setColor(this.backgroundColor);
        g.setFont(this.defaultFont);
        g.setStroke(new BasicStroke(5));
        super.paint(g);
        for (int j = 0; j < this.tiles.size(); j++)
        {
            List<Tile> rows  = this.tiles.get(j);
            for (int i = 0; i < rows.size(); i++)
            {
                Tile tile = rows.get(i);
                Rectangle rect = new Rectangle(tile.xCord, tile.yCord, Tile.defaultTileSize, Tile.defaultTileSize);

                g.setColor(Color.BLACK);
                g.drawRect(rect.x, rect.y, rect.width, rect.height);

                TileState state = tile.getState();
                if (state != TileState.EMPTY)
                {
                    String text = Integer.toString(tile.getValue());
                    FontMetrics fm = g.getFontMetrics();
                    int xOffset = (rect.width  - fm.stringWidth(text)) / 2;
                    int yOffset = (rect.height  - fm.getHeight()) / 2 + (int)(Tile.defaultTileSize / 1.2);
                    g.setColor(state == TileState.LOCKED ? Color.RED : Color.BLACK);
                    g.drawString(text, rect.x + xOffset, rect.y + yOffset);
                }
            }

        }
        String currentTileText = "Tile Value: " + this.currentTileValue;
        g.drawString(currentTileText, 40, 60);
    }
}
