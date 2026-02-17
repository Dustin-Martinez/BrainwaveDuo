package entity;

import main.KeyHandler;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import main.GamePanel;

public class Player extends Entity{
    KeyHandler keyH;

    public final int screenX;
    public final int screenY;
    public int hasKey = 0;

    // Track the current NPC being interacted with
    private Entity currentNPC = null;

    // Add heart system
    public int maxHearts = 6;
    public int currentHearts = 6;
    public boolean isInvulnerable = false;
    public int invulnerableTimer = 0;

    private boolean isWalking = false;
    private boolean walkSoundPlaying = false;

    public Player(GamePanel gp, KeyHandler keyH){

        super(gp);
        
        this.keyH = keyH;
        
        screenX = gp.screenWidth/2 - (gp.tileSize/2);
        screenY = gp.screenHeight/2 - (gp.tileSize/2);

        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 16;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 32;
        solidArea.height = 32;

        setDefaultValues();
        getPlayerImage();
    }
        public void setDefaultValues(){

            worldX = gp.tileSize * 4;
            worldY = gp.tileSize* 4;
            speed = 4;
            direction = "down";
    }

    public void getPlayerImage(){

        up1 = setup("/res/player/up1");
        up2 = setup("/res/player/up2");
        down1 = setup("/res/player/down1");
        down2 = setup("/res/player/down2");
        left1 = setup("/res/player/left1");
        left2 = setup("/res/player/left2");
        right1 = setup("/res/player/right1");
        right2 = setup("/res/player/right2");
    }

    public void update(){
        // Only process movement if in play state
        if (gp.gameState == gp.playState) {
            // Check if player is moving
            boolean wasWalking = isWalking;
            isWalking = keyH.upPressed || keyH.downPressed || keyH.leftPressed || keyH.rightPressed;

            if(isWalking){
                if(keyH.upPressed == true){
                    direction = "up";
                }
                else if(keyH.downPressed == true){
                    direction = "down";
                }
                else if(keyH.leftPressed == true){
                    direction = "left";
                }
                else if(keyH.rightPressed == true){
                    direction = "right";
                }

                //tile collision
                collisionOn = false;
                gp.cChecker.checkTile(this);
                
                //check obj collision
                int objIndex = gp.cChecker.checkObject(this, true);
                pickUpObject(objIndex);

                //npc collision
                interactNPC();

                //collision == false, they can move
                if(collisionOn == false) {
                    switch(direction){
                        case "up":
                        worldY-= speed;
                        break;
                        case"down":
                        worldY += speed;
                        break;
                        case "right":
                        worldX += speed;
                        break;
                        case "left":
                        worldX -= speed;
                        break;
                    }

                    // Start walking sound only if we weren't walking before
                    if (!wasWalking) {
                        stopWalkingSound(); // Stop any existing sound first
                        gp.se.setFile(0);
                        gp.se.loop();
                        walkSoundPlaying = true;
                    }
                } else {
                    // Stop sound if we hit a collision
                    stopWalkingSound();
                }
        
                spriteCounter++;
                if(spriteCounter > 10){
                    if(spriteNum == 1){
                        spriteNum = 2;
                    }
                    else if(spriteNum == 2){
                        spriteNum = 1;
                    }
                    spriteCounter = 0;
                }
            } else {
                // Player is not walking or is colliding, stop the sound
                stopWalkingSound();
            }
        } else {
            // Not in play state, ensure walking sound is stopped
            stopWalkingSound();
        }

        // Update invulnerability timer
        if (isInvulnerable) {
            invulnerableTimer--;
            if (invulnerableTimer <= 0) {
                isInvulnerable = false;
            }
        }
    }

    private void stopWalkingSound() {
        if (walkSoundPlaying) {
            gp.se.stop();
            walkSoundPlaying = false;
        }
    }

    public void interactNPC() {
        for (int i = 0; i < gp.npc.length; i++) {
            if (gp.npc[i] != null && 
                Math.abs(worldX - gp.npc[i].worldX) < gp.tileSize && 
                Math.abs(worldY - gp.npc[i].worldY) < gp.tileSize) {
                // Stop walking sound when colliding with NPC
                stopWalkingSound();
                collisionOn = true; // Set collision to true when hitting NPC
                gp.npc[i].speak();
                return;
            }
        }
    }

    // Method to get current NPC
    public Entity getCurrentNPC() {
        return currentNPC;
    }

    public void pickUpObject(int i){
        if(i != 999){
            String objectName = gp.obj[i].name;

            switch(objectName){
                case "Key":
                    hasKey++;
                    gp.obj[i] = null;
                    gp.playSE(2); // Key pickup sound
                    System.out.println("Playing key pickup sound"); // Debug log
                    break;
                case "Door":
                    if(hasKey >= 2){
                        System.out.println("Opening Door"); // Debug log
                        gp.obj[i] = null;
                        hasKey -= 2;
                        gp.playSE(5); // Door opening sound
                    }
                    break;
                case "Door2":
                    if(hasKey >= 3){
                        System.out.println("Opening Door2"); // Debug log
                        gp.obj[i] = null;
                        hasKey -= 3;
                        gp.playSE(5); // Door opening sound
                    }
                    break;
                case "Door3":
                    if(hasKey >= 4){
                        System.out.println("Opening Door3"); // Debug log
                        gp.obj[i] = null;
                        hasKey -= 4;
                        gp.playSE(5); // Door opening sound
                    }
                    break;
            }
        }
    }

    public void draw(Graphics2D g2){
        BufferedImage image = null;

        switch(direction){
            case "up":
            if(spriteNum == 1){
                    image = up1;
                }
            if(spriteNum == 2){
                image = up2;
            }
                break;

            case "down":
            if(spriteNum == 1){
                image = down1;
            }
            if(spriteNum == 2){
                image = down2;
            }
                break;

            case "left":
            if(spriteNum == 1){
                image = left1;
            }
            if(spriteNum == 2){
                image = left2;
            }
                break;

            case "right":
            if(spriteNum == 1){
                image = right1;
            }
            if(spriteNum == 2){
                image = right2;
            }
            break;
        }
        // g2.setColor(Color.WHITE);
        g2.drawImage(image, screenX, screenY, null);
        // g2.fillRect (x, y, gp.tileSize, gp.tileSize);
    }

    public boolean isInteractingWith(Entity entity) {
        int xDistance = Math.abs(worldX - entity.worldX);
        int yDistance = Math.abs(worldY - entity.worldY);
        
        // Check if player is within interaction range (1 tile) of the entity
        return xDistance < gp.tileSize && yDistance < gp.tileSize;
    }

    @Override
    public void speak() {
        // Player doesn't need to speak
    }

    public void loseHeart() {
        if (!isInvulnerable) {
            currentHearts--;
            isInvulnerable = true;
            invulnerableTimer = 60;
            
            if (currentHearts <= 0) {
                gp.gameState = gp.gameOverState;
                gp.playSE(1); // Updated index for game over sound
            }
        }
    }
}