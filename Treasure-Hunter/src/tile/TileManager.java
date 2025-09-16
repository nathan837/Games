package tile;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import javax.imageio.ImageIO;
import main.GamePanel;

public class TileManager {
    
    GamePanel gp;
    Tile[] tile;
    int[][] mapTileNum;   // fixed [row][col]

    public TileManager(GamePanel gp) {
        this.gp = gp;
        tile = new Tile[10]; // prepare 10 slots for now

        // Matrix should be [rows][cols]
        mapTileNum = new int[gp.maxScreenRow][gp.maxScreenCol];

        getTileImage();
        loadMap();
    }

    public void getTileImage() {
        try {
            tile[0] = new Tile();
            tile[0].image = ImageIO.read(getClass().getResourceAsStream("/res/tiles/grass.png"));

            tile[1] = new Tile();
            tile[1].image = ImageIO.read(getClass().getResourceAsStream("/res/tiles/wall.png"));

            tile[2] = new Tile();
            tile[2].image = ImageIO.read(getClass().getResourceAsStream("/res/tiles/water.png"));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadMap() {
        try {
            InputStream is = getClass().getResourceAsStream("/res/maps/map.txt");
            if (is == null) {
                throw new IOException("Map file not found at /res/maps/map.txt");
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            int row = 0;
            while (row < gp.maxScreenRow) {
                String line = br.readLine();
                if (line == null) break; // safety if file ends early

                String[] numbers = line.split(" ");
                for (int col = 0; col < gp.maxScreenCol; col++) {
                    int num = Integer.parseInt(numbers[col]);
                    mapTileNum[row][col] = num; // correct indexing
                }
                row++;
            }

            br.close();
        } catch (Exception e) {
            e.printStackTrace(); // show error if map missing or invalid
        }
    }

    public void draw(Graphics2D g2) {
        int row = 0;
        int y = 0;

        while (row < gp.maxScreenRow) {
            int col = 0;
            int x = 0;

            while (col < gp.maxScreenCol) {
                int tileNum = mapTileNum[row][col];

                if (tileNum < tile.length && tile[tileNum] != null) {
                    g2.drawImage(tile[tileNum].image, x, y, gp.tileSize, gp.tileSize, null);
                }

                col++;
                x += gp.tileSize;
            }

            row++;
            y += gp.tileSize;
        }
    }
}
