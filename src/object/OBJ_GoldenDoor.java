package object;

import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.Rectangle;

public class OBJ_GoldenDoor extends SuperObject {
    
    public OBJ_GoldenDoor() {
        name = "GoldenDoor";
        try {
            image = ImageIO.read(getClass().getResourceAsStream("/res/objects/goldendoor.png"));
        } catch(IOException e) {
            e.printStackTrace();
        }
        collision = true;
        solidArea = new Rectangle(0, 0, 72, 72);
    }
} 