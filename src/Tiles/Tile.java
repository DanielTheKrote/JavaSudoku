package Tiles;

public class Tile
{
    public int xCord;
    public int yCord;
    public TileState state;

    public static int defaultTileSize = 80;

    public Tile(int x, int y)
    {
        this.xCord = x;
        this.yCord = y;
        this.state = TileState.EMPTY;
    }
}
