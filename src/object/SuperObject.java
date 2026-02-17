    package object;

    import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

    import main.GamePanel;

    public class SuperObject {

        public BufferedImage image;
        public String name;
        public boolean collision = false;
        public int worldX, worldY;
        public Rectangle solidArea = new Rectangle(0, 0, 48, 48);
        public int solidAreaDefaultX = 0;
        public int solidAreaDefaultY = 0;


        public void draw(Graphics2D g2, GamePanel gp){

            int screenX = worldX - gp.player.worldX + gp.player.screenX;
            int screenY = worldY - gp.player.worldY + gp.player.screenY;

            if(worldX + gp.tileSize > gp.player.worldX - gp.player.screenX && 
            worldX - gp.tileSize < gp.player.worldX + gp.player.screenX &&
            worldY + gp.tileSize > gp.player.worldY - gp.player.screenY &&
            worldY - gp.tileSize < gp.player.worldY + gp.player.screenY){
                // Use different sizes based on object type
                if (name.equals("Door")) {
                    // Door at 1.5x size
                    int size = (int)(gp.tileSize * 1);
                    g2.drawImage(image, screenX, screenY, size, size, null);
                } else {
                    // Other objects (like keys) at normal size
                    g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);
                }
            } 

        }

    }
