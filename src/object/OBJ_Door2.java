package object;

import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.Rectangle;

public class OBJ_Door2 extends SuperObject {
    
    public OBJ_Door2() {
        name = "Door2";
        try {
            image = ImageIO.read(getClass().getResourceAsStream("/res/objects/door2.png"));
        } catch(IOException e) {
            e.printStackTrace();
        }
        collision = true;
        solidArea = new Rectangle(0, 0, 72, 72);
    }
}
