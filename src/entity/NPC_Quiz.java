package entity;

import main.GamePanel;
import object.OBJ_Key;

public class NPC_Quiz extends Entity {
    private int centerX, centerY;
    private int moveRange = 40; // Range of movement
    private int moveSpeed = 1;  // Speed of movement
    private int moveState = 0; // 0:right, 1:down, 2:left, 3:up
    private int stepCount = 0;
    private int moveOffset; // New variable for offset movement
    private int npcIndex; // Add this to track which NPC this is
    public boolean hasShownIntro = false;
    private String npcType;  // Add this field to store NPC type
    private int delayCounter = 0;
    private int randomDelay;
    private boolean isMoving = false;
    public boolean hasGivenReward = false;
    
    public NPC_Quiz(GamePanel gp, String[][] questions, int[] answers, int moveOffset, int npcIndex) {
        super(gp);
        
        // Set NPC type based on index
        switch(npcIndex) {
            case 0:
                npcType = "Math";
                break;
            case 1:
                npcType = "Science";
                break;
            case 2:
                npcType = "Knowledge";
                break;
            case 3:
                npcType = "Gaming";
                break;
            case 4:
                npcType = "Geography";
                break;
            case 5:
                npcType = "History";
                break;
            case 6:
                npcType = "Literature";
                break;
            case 7:
                npcType = "Art";
                break;
            case 8:
                npcType = "Music";
                break;
            default:
                npcType = "Unknown";
        }
        
        this.npcIndex = npcIndex;
        direction = "down";
        speed = 0;
        this.moveOffset = moveOffset;
        stepCount = moveOffset;
        
        // Set the questions and answers
        setQuestions(questions, answers);
        
        getNPCImage();
        
        // Debug print
        System.out.println("Created " + npcType + " Teacher with index " + npcIndex);
        
        // Add random delay between 0-60 frames (0-1 second at 60 FPS)
        randomDelay = (int)(Math.random() * 60);
        delayCounter = randomDelay;
    }
    
    public void getNPCImage() {
        switch(npcIndex) {
            case 0: // Math Teacher
                up1 = setup("/res/npc/npcOne_up1");
                up2 = setup("/res/npc/npcOne_up2");
                down1 = setup("/res/npc/npcOne_down1");
                down2 = setup("/res/npc/npcOne_down2");
                left1 = setup("/res/npc/npcOne_left1");
                left2 = setup("/res/npc/npcOne_left2");
                right1 = setup("/res/npc/npcOne_right1");
                right2 = setup("/res/npc/npcOne_right2");
                break;
                
            case 1: // Science Teacher
                up1 = setup("/res/npc/npcOne_up1");
                up2 = setup("/res/npc/npcOne_up2");
                down1 = setup("/res/npc/npcOne_down1");
                down2 = setup("/res/npc/npcOne_down2");
                left1 = setup("/res/npc/npcOne_left1");
                left2 = setup("/res/npc/npcOne_left2");
                right1 = setup("/res/npc/npcOne_right1");
                right2 = setup("/res/npc/npcOne_right2");
                break;
                
            case 2: // Knowledge Master
                up1 = setup("/res/npc/npcTwo_up1");  // Using npcTwo sprites
                up2 = setup("/res/npc/npcTwo_up2");
                down1 = setup("/res/npc/npcTwo_down1");
                down2 = setup("/res/npc/npcTwo_down2");
                left1 = setup("/res/npc/npcTwo_left1");
                left2 = setup("/res/npc/npcTwo_left2");
                right1 = setup("/res/npc/npcTwo_right1");
                right2 = setup("/res/npc/npcTwo_right2");
                break;
                
            case 3: // Gaming Expert
                up1 = setup("/res/npc/npcTwo_up1");  // Using npcTwo sprites
                up2 = setup("/res/npc/npcTwo_up2");
                down1 = setup("/res/npc/npcTwo_down1");
                down2 = setup("/res/npc/npcTwo_down2");
                left1 = setup("/res/npc/npcTwo_left1");
                left2 = setup("/res/npc/npcTwo_left2");
                right1 = setup("/res/npc/npcTwo_right1");
                right2 = setup("/res/npc/npcTwo_right2");
                break;
                
            case 4: // Geography Teacher
                up1 = setup("/res/npc/npcTwo_up1");  // Using npcTwo sprites
                up2 = setup("/res/npc/npcTwo_up2");
                down1 = setup("/res/npc/npcTwo_down1");
                down2 = setup("/res/npc/npcTwo_down2");
                left1 = setup("/res/npc/npcTwo_left1");
                left2 = setup("/res/npc/npcTwo_left2");
                right1 = setup("/res/npc/npcTwo_right1");
                right2 = setup("/res/npc/npcTwo_right2");
                break;
                
            case 5: // Geography Teacher
                up1 = setup("/res/npc/npcThree_up1");  // Using npcTwo sprites
                up2 = setup("/res/npc/npcThree_up2");
                down1 = setup("/res/npc/npcThree_down1");
                down2 = setup("/res/npc/npcThree_down2");
                left1 = setup("/res/npc/npcThree_left1");
                left2 = setup("/res/npc/npcThree_left2");
                right1 = setup("/res/npc/npcThree_right1");
                right2 = setup("/res/npc/npcThree_right2");
                break;

            case 6: // Geography Teacher
                up1 = setup("/res/npc/npcThree_up1");  // Using npcTwo sprites
                up2 = setup("/res/npc/npcThree_up2");
                down1 = setup("/res/npc/npcThree_down1");
                down2 = setup("/res/npc/npcThree_down2");
                left1 = setup("/res/npc/npcThree_left1");
                left2 = setup("/res/npc/npcThree_left2");
                right1 = setup("/res/npc/npcThree_right1");
                right2 = setup("/res/npc/npcThree_right2");
                break;

            case 7: // Geography Teacher
                up1 = setup("/res/npc/npcThree_up1");  // Using npcTwo sprites
                up2 = setup("/res/npc/npcThree_up2");
                down1 = setup("/res/npc/npcThree_down1");
                down2 = setup("/res/npc/npcThree_down2");
                left1 = setup("/res/npc/npcThree_left1");
                left2 = setup("/res/npc/npcThree_left2");
                right1 = setup("/res/npc/npcThree_right1");
                right2 = setup("/res/npc/npcThree_right2");
                break;
            
            case 8: // Geography Teacher
                up1 = setup("/res/npc/npcThree_up1");  // Using npcTwo sprites
                up2 = setup("/res/npc/npcThree_up2");
                down1 = setup("/res/npc/npcThree_down1");
                down2 = setup("/res/npc/npcThree_down2");
                left1 = setup("/res/npc/npcThree_left1");
                left2 = setup("/res/npc/npcThree_left2");
                right1 = setup("/res/npc/npcThree_right1");
                right2 = setup("/res/npc/npcThree_right2");
                break;

            
            default: // Fallback to default sprite
                up1 = setup("/res/npc/npcOne_up1");
                up2 = setup("/res/npc/npcOne_up2");
                down1 = setup("/res/npc/npcOne_down1");
                down2 = setup("/res/npc/npcOne_down2");
                left1 = setup("/res/npc/npcOne_left1");
                left2 = setup("/res/npc/npcOne_left2");
                right1 = setup("/res/npc/npcOne_right1");
                right2 = setup("/res/npc/npcOne_right2");
                break;
        }
    }

    @Override
    public void update() {
        // Add delay before starting movement
        if (!isMoving) {
            delayCounter--;
            if (delayCounter <= 0) {
                isMoving = true;
                delayCounter = randomDelay;
            }
            return;
        }

        // Move in square pattern
        switch(moveState) {
            case 0: // Moving right
                worldX += moveSpeed;
                direction = "right";
                stepCount++;
                if(stepCount >= moveRange) {
                    stepCount = 0;
                    moveState = 1;
                    // Add small random delay between direction changes
                    delayCounter = (int)(Math.random() * 20);
                    isMoving = false;
                }
                break;
                
            case 1: // Moving down
                worldY += moveSpeed;
                direction = "down";
                stepCount++;
                if(stepCount >= moveRange) {
                    stepCount = 0;
                    moveState = 2;
                    delayCounter = (int)(Math.random() * 20);
                    isMoving = false;
                }
                break;
                
            case 2: // Moving left
                worldX -= moveSpeed;
                direction = "left";
                stepCount++;
                if(stepCount >= moveRange) {
                    stepCount = 0;
                    moveState = 3;
                    delayCounter = (int)(Math.random() * 20);
                    isMoving = false;
                }
                break;
                
            case 3: // Moving up
                worldY -= moveSpeed;
                direction = "up";
                stepCount++;
                if(stepCount >= moveRange) {
                    stepCount = 0;
                    moveState = 0;
                    delayCounter = (int)(Math.random() * 20);
                    isMoving = false;
                }
                break;
        }

        // Handle sprite animation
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

    public void setCenter(int x, int y) {
        this.centerX = x;
        this.centerY = y;
        this.worldX = x;
        this.worldY = y;
    }

    // Add method to set initial movement state (for staggered starting positions)
    public void setInitialMoveState(int state) {
        this.moveState = state;
    }

    @Override
    public void speak() {
        if (!hasShownIntro) {
            // Set introduction based on NPC type
            switch(npcIndex) {
                case 0:
                    gp.ui.currentDialogue = "Hello! I'm algorithm master\nReady for some algorithm questions?";
                    break;
                case 1:
                    gp.ui.currentDialogue = "Greetings! I'm the Math Teacher.\nLet's explore mathematics!";
                    break;
                case 2:
                    gp.ui.currentDialogue = "Hi there! I'm the computer expert.\nTest your computer knowledge!";
                    break;
                case 3:
                    gp.ui.currentDialogue = "Hi there! I'm the Technician.\nTest your computer knowledge!";
                    break;
                case 4:
                    gp.ui.currentDialogue = "Hey gamer! I'm the Gaming Expert.\nLet's talk computer!";
                    break;
                case 5:
                    gp.ui.currentDialogue = "Welcome! I'm the Professor.\nLet's talk about odd and even numbers!";
                    break;
                case 6:
                    gp.ui.currentDialogue = "Greetings! I'm Mathematician.\nLet's journey through mathematics!";
                    break;
                case 7:
                    gp.ui.currentDialogue = "Hello! I'm the Engineer.\nLet's explore robots and Artificial Intelligence!";
                    break;
                case 8:
                    gp.ui.currentDialogue = "Welcome! I'm the hardware expert.\nLet's create something techy!";
                    break;
                default:
                    gp.ui.currentDialogue = "Hello! I'm a teacher.";
            }
            hasShownIntro = true;
        } else if (hasGivenReward) {
            // If quiz is completed, give reward and return to play state
            giveReward();
            gp.gameState = gp.playState;
            return;
        } else {
            // Show current question and options
            String questionText = questions[currentQuestionIndex][0];
            String option1 = "1. " + questions[currentQuestionIndex][1];
            String option2 = "2. " + questions[currentQuestionIndex][2];
            String option3 = "3. " + questions[currentQuestionIndex][3];
            
            gp.ui.currentDialogue = questionText + "\n\n" + 
                                   option1 + "\n" +
                                   option2 + "\n" +
                                   option3;
        }
        
        gp.gameState = gp.dialogueState;
    }

    public void giveReward() {
        // Create and place a key where the NPC was standing
        OBJ_Key key = new OBJ_Key();
        key.worldX = this.worldX;
        key.worldY = this.worldY;
        
        // Find the first empty slot in the obj array
        for (int i = 0; i < gp.obj.length; i++) {
            if (gp.obj[i] == null) {
                gp.obj[i] = key;
                System.out.println("Key placed in slot " + i + " for " + npcType + " Teacher");
                break;
            }
        }
        
        // Remove only this specific NPC
        for (int i = 0; i < gp.npc.length; i++) {
            if (gp.npc[i] == this) {
                gp.npc[i] = null;
                // Make the AI pet show congratulations
                if (gp.ai != null) {
                    gp.ai.dialogues[0] = "Great job! You solved the " + npcType + " quiz!";
                    gp.ai.speak();
                }
                break;
            }
        }
    }

    @Override
    public void checkAnswer(int choice) {
        if (hasGivenReward) return;

        if (choice == correctAnswers[currentQuestionIndex]) {
            currentQuestionIndex++;
            if (currentQuestionIndex < questions.length) {
                String questionText = questions[currentQuestionIndex][0];
                String option1 = "1. " + questions[currentQuestionIndex][1];
                String option2 = "2. " + questions[currentQuestionIndex][2];
                String option3 = "3. " + questions[currentQuestionIndex][3];
                
                gp.ui.currentDialogue = "Correct!\n\n" +
                                       questionText + "\n\n" +
                                       option1 + "\n" +
                                       option2 + "\n" +
                                       option3;
            } else {
                // All questions answered correctly
                gp.ui.currentDialogue = "Congratulations! You've mastered the " + npcType + " quiz!";
                hasGivenReward = true;
            }
        } else {
            // Player loses a heart when answering incorrectly
            gp.player.loseHeart();
            
            // Check if player has lost all hearts
            if (gp.player.currentHearts <= 0) {
                gp.ui.currentDialogue = "Game Over! You've lost all your hearts!";
                gp.gameState = gp.gameOverState;
            } else {
                String questionText = questions[currentQuestionIndex][0];
                String option1 = "1. " + questions[currentQuestionIndex][1];
                String option2 = "2. " + questions[currentQuestionIndex][2];
                String option3 = "3. " + questions[currentQuestionIndex][3];
                
                gp.ui.currentDialogue = "Incorrect! You lost a heart!\nRemaining hearts: " + 
                                       gp.player.currentHearts + "\n\n" +
                                       questionText + "\n\n" +
                                       option1 + "\n" +
                                       option2 + "\n" +
                                       option3;
                gp.gameState = gp.dialogueState;
            }
        }
    }

    @Override
    public void setQuestions(String[][] questionSet, int[] answerSet) {
        questions = questionSet;
        correctAnswers = answerSet;
        currentQuestionIndex = 0;
    }

    // Add this getter method
    public boolean hasShownIntro() {
        return hasShownIntro;
    }
}