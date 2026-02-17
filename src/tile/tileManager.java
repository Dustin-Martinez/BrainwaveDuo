package tile;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.UtilityTool;

public class tileManager {
    
    GamePanel gp;
    public Tile [] tile;
    public int mapTileNum[][];

    public tileManager(GamePanel gp) {

        this.gp = gp;

        tile = new Tile[60];
        mapTileNum = new int[gp.maxWorldCol][gp.maxWorldRow];

        getTileImage();
        loadMap();
    }

    public void getTileImage(){
        for (int i = 0; i < tile.length; i++) {
            setup(i, "000", false);
        }

        //placeholder
        setup(11,"001", false);
        setup(12,"002", false);
        setup(13, "003", false);
        setup(14, "004", false);
        setup(16, "006", true);
        setup(17, "007", false);
        setup(18, "008", true);
        setup(19, "009", true);
        setup(20,"010", true);
        setup(21,"011", true);
        setup(22,"012", true);
        setup(23,"013", true);
        setup(24,"014", true);
        setup(25,"015", true);
        setup(26,"016", true);
        setup(27,"017", true);
        setup(28,"018", true);
        setup(29,"019", true);
        setup(30,"020", true);
        setup(31,"021", true);
        setup(32,"022", true);
        setup(33,"023", false);
        setup(34,"024", true);
        setup(35,"025", true);
        setup(36,"026", true);
        setup(37,"027", true);
        setup(38,"028", true);
        setup(39,"029", true);
        setup(40,"030", true);
        setup(41,"031", true);
        setup(42,"032", false);
        
    }

    public void setup(int index, String imageName, Boolean collision) {

        UtilityTool uTool = new UtilityTool();

        try {
            tile[index] = new Tile();
            tile[index].image = ImageIO.read(getClass().getResourceAsStream("/res/tiles/" + imageName + ".png"));
            tile[index].image = uTool.scaleImage(tile[index].image, gp.tileSize, gp.tileSize);
            tile[index].collision = collision;

        } catch(IOException e){
            e.printStackTrace();
        }
    }

    public void loadMap(){
        try{
            InputStream is = getClass().getResourceAsStream("/res/maps/world01.txt");
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            int col = 0;
            int row = 0;
            
            while(col < gp.maxWorldCol && row < gp.maxWorldRow) {

                String line = br.readLine();

                while(col < gp.maxWorldCol){

                    String numbers[] = line.split(" ");

                    int num = Integer.parseInt(numbers[col]);

                    mapTileNum[col][row] = num;
                    col++;
                }
                if(col == gp.maxWorldCol){
                    col = 0;
                    row++;
                }
            }
            br.close();

        }catch(Exception e){
            
        }
    }
    public void draw(Graphics2D g2) {
        
        int worldCol = 0;
        int worldRow = 0;

        while(worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow){

            int tilenum = mapTileNum[worldCol][worldRow];

            int worldX = worldCol * gp.tileSize;
            int worldY = worldRow * gp.tileSize;
            int screenX = worldX - gp.player.worldX + gp.player.screenX;
            int screenY = worldY - gp.player.worldY + gp.player.screenY;
            if(worldX + gp.tileSize > gp.player.worldX - gp.player.screenX && 
                worldX - gp.tileSize < gp.player.worldX + gp.player.screenX &&
                worldY + gp.tileSize > gp.player.worldY - gp.player.screenY &&
                worldY - gp.tileSize < gp.player.worldY + gp.player.screenY){

                g2.drawImage(tile[tilenum].image, screenX, screenY, null);
            } 
            
            worldCol++;

            if(worldCol == gp.maxWorldCol){
                worldCol = 0;
                worldRow++;
            }
        }
    }
}
