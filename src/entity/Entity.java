package entity;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import main.GamePanel;
import main.UtilityTool;
import object.OBJ_Key;

public abstract class Entity {
    GamePanel gp;
    public int worldX, worldY;
    public int speed;

    public BufferedImage stand1, stand2, up1, up2, down1, down2, left1, left2, right1, right2;
    public String direction;

    public int spriteCounter = 0;
    public int spriteNum = 1;
    public Rectangle solidArea = new Rectangle(0, 0, 48, 48);
    public int solidAreaDefaultX, solidAreaDefaultY;
    public boolean collisionOn = false;
    public int actionLockCounter = 0;
    public String dialogues[] = new String[20];
    int dialogueIndex = 0;

    // Fields for multiple-choice questions
    protected String[][] questions; // Stores questions and options
    protected int[] correctAnswers; // Stores correct answers for each question
    protected int currentQuestionIndex = 0; // Tracks the current question
    protected boolean hasGivenReward = false; // Tracks if the reward has been given

    public Entity(GamePanel gp) {
        this.gp = gp;
    }

    public void setAction() {}

    public abstract void speak();

    public void update() {
        setAction();

        collisionOn = false;
        gp.cChecker.checkTile(this);
        gp.cChecker.checkPlayer(this);

        // If no collision, move the entity
        if (collisionOn == false) {
            switch (direction) {
                case "up":
                    worldY -= speed;
                    break;
                case "down":
                    worldY += speed;
                    break;
                case "right":
                    worldX += speed;
                    break;
                case "left":
                    worldX -= speed;
                    break;
            }
        }

        // Handle sprite animation
        spriteCounter++;
        if (spriteCounter > 10) {
            if (spriteNum == 1) {
                spriteNum = 2;
            } else if (spriteNum == 2) {
                spriteNum = 1;
            }
            spriteCounter = 0;
        }
    }

    public void draw(Graphics2D g2) {
        BufferedImage image = null;
        int screenX = worldX - gp.player.worldX + gp.player.screenX;
        int screenY = worldY - gp.player.worldY + gp.player.screenY;

        // Only draw the entity if it's within the screen bounds
        if (worldX + gp.tileSize > gp.player.worldX - gp.player.screenX &&
            worldX - gp.tileSize < gp.player.worldX + gp.player.screenX &&
            worldY + gp.tileSize > gp.player.worldY - gp.player.screenY &&
            worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {

            switch (direction) {
                case "up":
                    if (spriteNum == 1) image = up1;
                    if (spriteNum == 2) image = up2;
                    break;
                case "down":
                    if (spriteNum == 1) image = down1;
                    if (spriteNum == 2) image = down2;
                    break;
                case "left":
                    if (spriteNum == 1) image = left1;
                    if (spriteNum == 2) image = left2;
                    break;
                case "right":
                    if (spriteNum == 1) image = right1;
                    if (spriteNum == 2) image = right2;
                    break;
            }

            g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);
        }
    }

    public BufferedImage setup(String imagePath, int width, int height) {
        UtilityTool uTool = new UtilityTool();
        BufferedImage image = null;

        try {
            image = ImageIO.read(getClass().getResourceAsStream(imagePath + ".png"));
            image = uTool.scaleImage(image, width, height);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return image;
    }

    // Keep the original setup method for regular sized images
    public BufferedImage setup(String imagePath) {
        return setup(imagePath, gp.tileSize, gp.tileSize);
    }

    // Methods for multiple-choice questions
    public void setQuestions(String[][] questions, int[] correctAnswers) {
        this.questions = questions;
        this.correctAnswers = correctAnswers;
    }

    public void checkAnswer(int choice) {
        if (hasGivenReward) {
            return; // Reward already given
        }
    
        if (choice == correctAnswers[currentQuestionIndex]) {
            currentQuestionIndex++;
            if (currentQuestionIndex < questions.length) {
                dialogues[0] = "Correct! Next question: " + questions[currentQuestionIndex][0];
                setDialogue();
            } else {
                dialogues[0] = "You answered all questions correctly! Here's your reward.";
                giveReward();
                hasGivenReward = true;
            }
        } else {
            dialogues[0] = "Incorrect! Try again: " + questions[currentQuestionIndex][0];
            setDialogue();
        }
    
        gp.gameState = gp.dialogueState;
    }

    protected void giveReward() {
        // Create and place a key where the NPC was standing
        OBJ_Key key = new OBJ_Key();
        key.worldX = this.worldX;
        key.worldY = this.worldY;
        
        // Find an empty slot in the objects array
        for (int i = 0; i < gp.obj.length; i++) {
            if (gp.obj[i] == null) {
                gp.obj[i] = key;
                break;
            }
        }
        
        // Remove the NPC
        for (int i = 0; i < gp.npc.length; i++) {
            if (gp.npc[i] == this) {
                gp.npc[i] = null;
                // Make the AI pet show the congratulatory message
                gp.ai.showCongratulations();
                break;
            }
        }
    }

    protected void setDialogue() {
        dialogues[0] = questions[currentQuestionIndex][0]; // Question
        dialogues[1] = questions[currentQuestionIndex][1]; // Option 1
        dialogues[2] = questions[currentQuestionIndex][2]; // Option 2
        dialogues[3] = questions[currentQuestionIndex][3]; // Option 3
    }
}