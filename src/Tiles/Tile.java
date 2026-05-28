package Tiles;

public class Tile
{
    public int xCord;
    public int yCord;
    private TileState state;
    private int value = 0;

    public static int defaultTileSize = 80;

    public static boolean isPointInsideTile(int px, int py, Tile tile)
    {
        int rx = tile.xCord, ry = tile.yCord, rh = Tile.defaultTileSize, rw = Tile.defaultTileSize;
        if (px >= rx &&
            px <= rx + rw &&
            py <= ry + rh &&
            py >= ry)
        {
            return true;
        }
        return false;
    }

    public Tile(int x, int y)
    {
        this.xCord = x;
        this.yCord = y;
        this.state = TileState.EMPTY;
    }

    public void setValue(int value)
    {
        if (value < 0 || value > 9)
        {
            return;
        }
        this.value = value;
    }

    public int getValue()
    {
        return value;
    }

    public TileState getState()
    {
        return state;
    }

    public void setState(TileState state)
    {
        this.state = state;
    }
}
