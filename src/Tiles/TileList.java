package Tiles;

import window.Window;

import java.util.ArrayList;
import java.util.List;

public class TileList
{
    private static int[][] defaultGame = {
            {0,0,3,0,2,0,6,0,0},
            {9,0,0,3,0,5,0,0,1},
            {0,0,1,8,0,6,4,0,0},
            {0,0,8,1,0,2,9,0,0},
            {7,0,0,0,0,0,0,0,8},
            {0,0,6,7,0,8,2,0,0},
            {0,0,2,6,0,9,5,0,0},
            {8,0,0,2,0,3,0,0,9},
            {0,0,5,0,1,0,3,0,0}
    };

    public static List<List<Tile>> generateTiles()
    {
        List<List<Tile>> rows = new ArrayList<>();
        int xOffset = (Window.windowWidth - Window.colCount * 80) / 2;
        int yOffset = (Window.windowHeight - Window.rowCount * 80) / 2;
        for (int j = 0; j < 9; j ++)
        {
            List<Tile> cols = new ArrayList<>();
            for (int i = 0; i < 9; i++)
            {
                Tile tile = new Tile(i * Tile.defaultTileSize + xOffset, j * Tile.defaultTileSize + yOffset);
                int value = defaultGame[j][i];
                tile.setValue(value);
                if (value != 0)
                {
                    tile.setState(TileState.LOCKED);
                }
                cols.add(tile);
            }
            rows.add(cols);
        }
        return rows;
    }
}
