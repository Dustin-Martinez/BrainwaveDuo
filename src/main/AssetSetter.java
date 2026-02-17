package main;

import entity.NPC_Quiz;
import entity.NPC_Boss;
import object.OBJ_Door;
import object.OBJ_Key;
import object.OBJ_GoldenDoor;
import object.OBJ_Door2;
import object.OBJ_Door3;

public class AssetSetter {
    
    GamePanel gp;
    
    // Define NPC positions as constants for easy manipulation
    private final int[][] NPC_POSITIONS = {
        {20, 4},  // NPC 0: {x, y} in tiles
        {30, 4},  // NPC 1
        {26, 24},  // NPC 2
        {19, 25},  // NPC 3
        {14, 23}   // NPC 4
    };

    private final int MOVE_RANGE = 40; // Define movement range constant

    public AssetSetter(GamePanel gp){
        this.gp = gp;
    }

    public void setObject(){
        // Regular door (requires 2 keys)
        gp.obj[5] = new OBJ_Door();
        gp.obj[5].worldX = 46* gp.tileSize;
        gp.obj[5].worldY = 7* gp.tileSize;

        // Special door (requires 3 keys)
        gp.obj[6] = new OBJ_Door2();
        gp.obj[6].worldX = 2* gp.tileSize;
        gp.obj[6].worldY = 27* gp.tileSize;

        // Door3 (requires 4 keys)
        gp.obj[7] = new OBJ_Door3();
        gp.obj[7].worldX = 37* gp.tileSize;
        gp.obj[7].worldY = 43* gp.tileSize;
    }

    public void setNPC(){
        // Clear existing NPCs first
        for (int i = 0; i < gp.npc.length; i++) {
            gp.npc[i] = null;
        }

        // Math Teacher
        String[][] mathQuestions = {
            {"What is an algorithm?", " A type of food", " A step-by-step process to solve a problem", " A type of computer game"},
            {"What comes after the number 3?", " 2", " 4", " 6"},
            {"Which number is bigger?", " 10", " 5", " 1"}
        };
        int[] mathAnswers = {2, 2, 1};
        gp.npc[0] = new NPC_Quiz(gp, mathQuestions, mathAnswers, 0, 0);
        gp.npc[0].worldX = gp.tileSize * 21;
        gp.npc[0].worldY = gp.tileSize * 3;

        // Science Teacher
        String[][] scienceQuestions = {
            {"10, 20, 30, __, 50?", " 40", " 45", " 60"},
            {"Which number comes between 3 and 5?", " 4", "6", "8"},
            {"What is the number that comes before 15?", "16", "17", "14"}
        };
        int[] scienceAnswers = {1, 1, 3};
        gp.npc[1] = new NPC_Quiz(gp, scienceQuestions, scienceAnswers, 10, 1);
        gp.npc[1].worldX = gp.tileSize * 31;
        gp.npc[1].worldY = gp.tileSize * 5;

        // Knowledge Master
        String[][] knowledgeQuestions = {
            {"What do we use a mouse for?", " To click on things on the computer screen", " To make food", " To play sports"},
            {"If you want to listen to music or sounds from a computer, which part do you use?", " Keyboard", " Mouse", " Speakers"},
            {"What is the \"internet\"?", " A big ocean", " A place to talk to friends, play games, and look for information on the computer", " A kind of animal"}
        };
        int[] knowledgeAnswers = {1, 3, 2};
        gp.npc[2] = new NPC_Quiz(gp, knowledgeQuestions, knowledgeAnswers, 20, 2);
        gp.npc[2].worldX = gp.tileSize * 27;
        gp.npc[2].worldY = gp.tileSize * 25;

        // Gaming Expert
        String[][] gamingQuestions = {
            {"What part of the computer shows pictures and videos?", "  Keyboard", " Screen", " Mouse"},
            {"What do we press to turn the computer on?", " A big red button", "The power button", "The mouse"},
            {"What do you press to make a letter appear on the screen?", " A key on the keyboard", " The mouse", " The speaker"}
        };
        int[] gamingAnswers = {2, 2, 1};
        gp.npc[3] = new NPC_Quiz(gp, gamingQuestions, gamingAnswers, 30, 3);
        gp.npc[3].worldX = gp.tileSize * 20;
        gp.npc[3].worldY = gp.tileSize * 24;

        // Geography Teacher
        String[][] geographyQuestions = {
            {"What part of the computer helps you print pictures or papers?", "  Printer", " Monitor", " Mouse"},
            {"Which of these can we use to play games on the computer?", " Keyboard", " Speakers", " Pillow"},
            {"Which part of the computer helps you talk to your friends online?", "  Keyboard", "  Microphone", "  Mouse"}
        };
        int[] geographyAnswers = {1, 1, 2};
        gp.npc[4] = new NPC_Quiz(gp, geographyQuestions, geographyAnswers, 40, 4);
        gp.npc[4].worldX = gp.tileSize * 14;
        gp.npc[4].worldY = gp.tileSize * 25;

        // History Teacher
        String[][] historyQuestions = {
            {"Which one doesn't belong?", " Dog", " Cat", " Bicycle"},
            {"Is 2 an even or odd number?", " Even", "  Odd", " Neither"},
            {"Is 7 an even or odd number?",  " Even", "  Odd", " Neither"}
        };
        int[] historyAnswers = {3, 1, 2};
        gp.npc[5] = new NPC_Quiz(gp, historyQuestions, historyAnswers, 40, 5);
        gp.npc[5].worldX = gp.tileSize * 15;
        gp.npc[5].worldY = gp.tileSize * 43;

        // Literature Professor
        String[][] literatureQuestions = {
            {"Is 4 an even or odd number?", " Even", "  Odd", " Neither"},
            {"Is 5 an even or odd number?", " Even", "  Odd", " Neither"},
            {"Is 12 an even or odd number?", " Even", "  Odd", " Neither"}
        };
        int[] literatureAnswers = {1, 2, 1};
        gp.npc[6] = new NPC_Quiz(gp, literatureQuestions, literatureAnswers, 50, 6);
        gp.npc[6].worldX = gp.tileSize * 24;
        gp.npc[6].worldY = gp.tileSize * 42;

        // Art Teacher
        String[][] artQuestions = {
            {" Which of these is a robot?", " A doll", " A vacuum cleaner that moves by itself", " A car"},
            {"Which one is a robot that can help people?", "  A robot that helps clean the house (like a vacuum)", " A cat", " A bike"},
            {"What do robots need to work?", " Food", " Batteries or power", " A blanket"}
        };
        int[] artAnswers = {2, 1, 2};
        gp.npc[7] = new NPC_Quiz(gp, artQuestions, artAnswers, 60, 7);
        gp.npc[7].worldX = gp.tileSize * 29;
        gp.npc[7].worldY = gp.tileSize * 45;

        // Music Teacher
        String[][] musicQuestions = {
            {"What is a camera for?", " To take pictures or videos", " To play games", " To make phone calls"},
            {"10. What is a game console?", " A machine where you can play video games", " A toy car", " A robot that cleans your house"},
            {"What is Wi-Fi?", " It helps your computer or phone connect to the internet without wires", " It makes your phone bigger", " It helps you read books"}
        };
        int[] musicAnswers = {1, 1, 1};
        gp.npc[8] = new NPC_Quiz(gp, musicQuestions, musicAnswers, 70, 8);
        gp.npc[8].worldX = gp.tileSize * 31;
        gp.npc[8].worldY = gp.tileSize * 42;

        // Boss NPC
        String[][] bossQuestions = {
            {"What is an algorithm?", " A type of food", " A step-by-step process to solve a problem", " A type of computer game"},
            {" Which of these is a robot?", " A doll", " A vacuum cleaner that moves by itself", " A car"},
            {"What do we use a mouse for?", " To click on things on the computer screen", " To make food", " To play sports"},
            {"Is 2 an even or odd number?", " Even", "  Odd", " Neither"},
            {"What is a camera for?", " To take pictures or videos", " To play games", " To make phone calls"},
        };
        int[] bossAnswers = {2, 2, 1, 1, 1};
        gp.npc[9] = new NPC_Boss(gp, bossQuestions, bossAnswers, 9);
        gp.npc[9].worldX = gp.tileSize * 45;  // Position the boss
        gp.npc[9].worldY = gp.tileSize * 42;
    }

    private void placeNPC(int index, NPC_Quiz npc) {
        if (index < NPC_POSITIONS.length && index < gp.npc.length) {
            gp.npc[index] = npc;
            int worldX = gp.tileSize * NPC_POSITIONS[index][0];
            int worldY = gp.tileSize * NPC_POSITIONS[index][1];
            npc.setCenter(worldX, worldY);
            npc.setInitialMoveState(index % 4);
        }
    }

    // Method to move a specific NPC to a new position
    public void moveNPC(int npcIndex, int newTileX, int newTileY) {
        if (npcIndex < gp.npc.length && gp.npc[npcIndex] != null) {
            gp.npc[npcIndex].worldX = gp.tileSize * newTileX;
            gp.npc[npcIndex].worldY = gp.tileSize * newTileY;
        }
    }

    // Method to move all NPCs by an offset
    public void moveAllNPCs(int tileXOffset, int tileYOffset) {
        for (int i = 0; i < gp.npc.length; i++) {
            if (gp.npc[i] != null) {
                gp.npc[i].worldX += gp.tileSize * tileXOffset;
                gp.npc[i].worldY += gp.tileSize * tileYOffset;
            }
        }
    }

    // Method to arrange NPCs in a circle
    public void arrangeNPCsInCircle(int centerX, int centerY, int radius) {
        int npcCount = 0;
        // Count how many NPCs we have
        for (int i = 0; i < gp.npc.length; i++) {
            if (gp.npc[i] != null) npcCount++;
        }

        if (npcCount > 0) {
            double angleStep = 2 * Math.PI / npcCount;
            int currentNPC = 0;

            for (int i = 0; i < gp.npc.length; i++) {
                if (gp.npc[i] != null) {
                    double angle = angleStep * currentNPC;
                    int newX = centerX + (int)(radius * Math.cos(angle));
                    int newY = centerY + (int)(radius * Math.sin(angle));
                    gp.npc[i].worldX = gp.tileSize * newX;
                    gp.npc[i].worldY = gp.tileSize * newY;
                    currentNPC++;
                }
            }
        }
    }

    // Method to arrange NPCs in a grid
    public void arrangeNPCsInGrid(int startX, int startY, int columns) {
        int currentX = startX;
        int currentY = startY;
        int column = 0;

        for (int i = 0; i < gp.npc.length; i++) {
            if (gp.npc[i] != null) {
                gp.npc[i].worldX = gp.tileSize * currentX;
                gp.npc[i].worldY = gp.tileSize * currentY;
                
                column++;
                if (column >= columns) {
                    column = 0;
                    currentX = startX;
                    currentY += 2; // Add some vertical spacing
                } else {
                    currentX += 2; // Add some horizontal spacing
                }
            }
        }
    }
}
