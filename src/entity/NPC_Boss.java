package entity;

import main.GamePanel;
import object.OBJ_Key;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.Rectangle;

public class NPC_Boss extends Entity {
    private int npcIndex;
    public boolean hasShownIntro = false;
    public boolean hasGivenReward = false;
    private String npcType = "Boss";
    private int spriteCounter = 0;
    private int spriteNum = 1;
    private final int SCALE = 4; // Adjust this value to change the size
    private boolean isShowingQuestion = false;
    public boolean waitingForEnter = false;  // Made public to access from KeyHandler

    public NPC_Boss(GamePanel gp, String[][] questions, int[] answers, int npcIndex) {
        super(gp);
        this.npcIndex = npcIndex;
        direction = "left"; // Set default direction to left
        speed = 0;
        setQuestions(questions, answers);
        getNPCImage();

        // Set up larger collision rectangle for the boss
        solidArea = new Rectangle();
        solidArea.x = 16 * SCALE;  // Adjusted for scale
        solidArea.y = 32 * SCALE;  // Adjusted for scale
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 64 * SCALE;   // Adjusted for scale
        solidArea.height = 64 * SCALE;  // Adjusted for scale
    }

    public void getNPCImage() {
        // Left direction sprites only
        left1 = setup("/res/npc/npcBoss_left1", gp.tileSize * SCALE, gp.tileSize * SCALE);
        left2 = setup("/res/npc/npcBoss_left2", gp.tileSize * SCALE, gp.tileSize * SCALE);
        
        // Set all other directions to null
        up1 = null;
        up2 = null;
        right1 = null;
        right2 = null;
        down1 = null;
        down2 = null;
    }

    @Override
    public void update() {
        // Simple animation between two frames
        spriteCounter++;
        if (spriteCounter > 12) {
            if (spriteNum == 1) {
                spriteNum = 2;
            } else if (spriteNum == 2) {
                spriteNum = 1;
            }
            spriteCounter = 0;
        }
    }

    @Override
    public void speak() {
        if (!hasShownIntro) {
            gp.ui.currentDialogue = "I am the Final Boss!\nProve your worth by answering my questions!";
            hasShownIntro = true;
            waitingForEnter = true;
            gp.gameState = gp.dialogueState;
        } else if (hasGivenReward) {
            // Remove the boss and show victory game over
            for (int i = 0; i < gp.npc.length; i++) {
                if (gp.npc[i] == this) {
                    gp.npc[i] = null;
                    break;
                }
            }
            gp.gameState = gp.gameOverState;
        } else if (waitingForEnter) {
            showCurrentQuestion();
            waitingForEnter = false;
            gp.gameState = gp.dialogueState;
        } else {
            gp.gameState = gp.dialogueState;
        }
    }

    private void showCurrentQuestion() {
        String questionText = questions[currentQuestionIndex][0];
        String option1 = "1. " + questions[currentQuestionIndex][1];
        String option2 = "2. " + questions[currentQuestionIndex][2];
        String option3 = "3. " + questions[currentQuestionIndex][3];
        
        gp.ui.currentDialogue = questionText + "\n\n" + 
                               option1 + "\n" +
                               option2 + "\n" +
                               option3;
    }

    @Override
    public void checkAnswer(int choice) {
        if (hasGivenReward) return;

        if (choice == correctAnswers[currentQuestionIndex]) {
            currentQuestionIndex++;
            if (currentQuestionIndex < questions.length) {
                gp.ui.currentDialogue = "Correct!\nPress ENTER to continue...";
                waitingForEnter = true;
            } else {
                gp.ui.currentDialogue = "Impressive! You have defeated me!\nPress ENTER to continue...";
                hasGivenReward = true;
                giveReward(); // Give reward first
                waitingForEnter = true; // Wait for Enter press
            }
        } else {
            // Player loses a heart when answering incorrectly
            gp.player.loseHeart();
            
            // Check if player has lost all hearts
            if (gp.player.currentHearts <= 0) {
                gp.ui.currentDialogue = "Game Over! You've lost all your hearts!";
                waitingForEnter = true;
                gp.gameState = gp.gameOverState;
            } else {
                gp.ui.currentDialogue = "Incorrect! You lost a heart!\nRemaining hearts: " + 
                                       gp.player.currentHearts + "\nPress ENTER to continue...";
                waitingForEnter = true;
                gp.gameState = gp.dialogueState;
            }
        }
    }

    @Override
    public void giveReward() {
        // Create and place a special boss key
        OBJ_Key key = new OBJ_Key();
        key.worldX = this.worldX;
        key.worldY = this.worldY;
        
        // Find the first empty slot in the obj array
        for (int i = 0; i < gp.obj.length; i++) {
            if (gp.obj[i] == null) {
                gp.obj[i] = key;
                System.out.println("Boss key placed in slot " + i);
                break;
            }
        }
        
        // Don't remove the boss immediately - let the final dialogue play first
        if (gp.ai != null) {
            gp.ai.dialogues[0] = "Congratulations! You've defeated the boss!";
            gp.ai.speak();
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        BufferedImage image = null;
        
        // Only handle left-facing sprites
        if (spriteNum == 1) {
            image = left1;
        } else if (spriteNum == 2) {
            image = left2;
        }
        
        if (image != null) {
            // Calculate screen position for the boss
            int screenX = worldX - gp.player.worldX + gp.player.screenX;
            int screenY = worldY - gp.player.worldY + gp.player.screenY;
            
            // Draw the boss at the calculated position
            g2.drawImage(image, screenX, screenY, null);
        }
    }

    public boolean hasShownIntro() {
        return hasShownIntro;
    }
} 