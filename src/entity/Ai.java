package entity;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import main.GamePanel;

public class Ai extends Entity {
    private Player player; // Reference to the player
    private final int followDistance = 64; // Distance to start following
    private final int maxDistance = 200; // Maximum distance before teleporting
    private boolean shouldShowCongrats = false; // New flag to control congratulation message
    private int pathTimer = 0;
    private int pathCounter = 0;
    private int pathLength = 0;
    private int[] pathX = new int[100];
    private int[] pathY = new int[100];
    private boolean isFollowingPath = false;
    private float moveSpeed = 3.5f; // Increased movement speed
    private float currentX, currentY; // For smooth movement

    public Ai(GamePanel gp, Player player) {
        super(gp);
        this.player = player;

        // Set default values
        speed = 3; // Increased base speed
        direction = "down"; // Initial direction

        // Set initial position (you can adjust this)
        worldX = gp.tileSize * 3;
        worldY = gp.tileSize * 3;
        currentX = worldX;
        currentY = worldY;

        // Set solid area for collision (optional)
        solidArea = new java.awt.Rectangle(8, 16, 32, 32);
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        // Load pet images (you need to create these)
        getPetImage();

        // Initialize dialogues array
        dialogues = new String[20];
        dialogues[0] = "You did a great job!";
    }

    public void getPetImage() {
        up1 = setup("/res/aiPet/pet_up1");
        up2 = setup("/res/aiPet/pet_up2");
        down1 = setup("/res/aiPet/pet_down1");
        down2 = setup("/res/aiPet/pet_down2");
        left1 = setup("/res/aiPet/pet_left1");
        left2 = setup("/res/aiPet/pet_left2");
        right1 = setup("/res/aiPet/pet_right1");
        right2 = setup("/res/aiPet/pet_right2");
    }

    public void showCongratulations() {
        shouldShowCongrats = true;
        gp.ui.currentDialogue = dialogues[0];
        gp.gameState = gp.dialogueState;
    }

    @Override
    public void update() {
        if (player == null) return;

        // Calculate distance to player
        int dx = player.worldX - worldX;
        int dy = player.worldY - worldY;
        double distance = Math.sqrt(dx * dx + dy * dy);

        // If too far from player, teleport beside them
        if (distance > maxDistance) {
            // Find a valid position near the player
            int[] validPosition = findValidTeleportPosition();
            if (validPosition != null) {
                worldX = validPosition[0];
                worldY = validPosition[1];
                currentX = worldX;
                currentY = worldY;
                isFollowingPath = false;
                return;
            }
        }

        // If too far from player, start following path
        if (distance > followDistance) {
            if (!isFollowingPath) {
                // Start new path
                pathLength = 0;
                pathCounter = 0;
                isFollowingPath = true;
                // Record player's position as target
                if (pathLength < pathX.length) {
                    pathX[pathLength] = player.worldX;
                    pathY[pathLength] = player.worldY;
                    pathLength++;
                }
            }
        } else {
            isFollowingPath = false;
        }

        // Follow the path if active
        if (isFollowingPath && pathCounter < pathLength) {
            // Get target position
            float targetX = pathX[pathCounter];
            float targetY = pathY[pathCounter];
            
            // Calculate direction to target
            float moveX = targetX - currentX;
            float moveY = targetY - currentY;
            
            // Normalize movement vector
            float length = (float) Math.sqrt(moveX * moveX + moveY * moveY);
            if (length > 0) {
                moveX = moveX / length * moveSpeed;
                moveY = moveY / length * moveSpeed;
            }

            // Store original position for collision checking
            float originalX = currentX;
            float originalY = currentY;

            // Try moving in both directions
            currentX += moveX;
            currentY += moveY;
            worldX = (int) currentX;
            worldY = (int) currentY;

            // Check for collisions
            collisionOn = false;
            gp.cChecker.checkTile(this);
            
            // If collision detected, try to slide along walls
            if (collisionOn) {
                currentX = originalX;
                worldX = (int) currentX;
                collisionOn = false;
                gp.cChecker.checkTile(this);
                
                if (!collisionOn) {
                    // Can move horizontally
                    currentY = originalY;
                    worldY = (int) currentY;
                } else {
                    // Try vertical movement only
                    currentX = originalX;
                    currentY = originalY + moveY;
                    worldX = (int) currentX;
                    worldY = (int) currentY;
                    collisionOn = false;
                    gp.cChecker.checkTile(this);
                    
                    if (collisionOn) {
                        // Reset to original position if both movements fail
                        currentX = originalX;
                        currentY = originalY;
                        worldX = (int) currentX;
                        worldY = (int) currentY;
                    }
                }
            }

            // Update direction for animation
            if (Math.abs(moveX) > Math.abs(moveY)) {
                if (moveX > 0) direction = "right";
                else direction = "left";
            } else {
                if (moveY > 0) direction = "down";
                else direction = "up";
            }

            // Update path counter when close enough to target
            if (Math.abs(currentX - targetX) < moveSpeed && Math.abs(currentY - targetY) < moveSpeed) {
                pathCounter++;
                if (pathCounter >= pathLength) {
                    isFollowingPath = false;
                }
            }

            // Handle animation
            spriteCounter++;
            if (spriteCounter > 8) {
                if (spriteNum == 1) spriteNum = 2;
                else if (spriteNum == 2) spriteNum = 1;
                spriteCounter = 0;
            }
        }

        // Show congratulations if needed
        if (shouldShowCongrats && gp.gameState != gp.dialogueState) {
            showCongratulations();
            shouldShowCongrats = false;
        }
    }

    private int[] findValidTeleportPosition() {
        // Try positions in a circle around the player
        int[] offsets = {-48, 0, 48}; // Try different positions (1 tile away)
        
        for (int xOffset : offsets) {
            for (int yOffset : offsets) {
                // Skip the exact player position
                if (xOffset == 0 && yOffset == 0) continue;
                
                // Try this position
                int testX = player.worldX + xOffset;
                int testY = player.worldY + yOffset;
                
                // Save current position
                int originalX = worldX;
                int originalY = worldY;
                
                // Test this position
                worldX = testX;
                worldY = testY;
                collisionOn = false;
                gp.cChecker.checkTile(this);
                
                // Restore position
                worldX = originalX;
                worldY = originalY;
                
                // If no collision, this is a valid position
                if (!collisionOn) {
                    return new int[]{testX, testY};
                }
            }
        }
        return null;
    }

    @Override
    public void draw(Graphics2D g2) {
        BufferedImage image = null;

        // Determine which image to draw based on direction and sprite number
        switch (direction) {
            case "up":
                if (spriteNum == 1) image = up1;
                else if (spriteNum == 2) image = up2;
                break;
            case "down":
                if (spriteNum == 1) image = down1;
                else if (spriteNum == 2) image = down2;
                break;
            case "left":
                if (spriteNum == 1) image = left1;
                else if (spriteNum == 2) image = left2;
                break;
            case "right":
                if (spriteNum == 1) image = right1;
                else if (spriteNum == 2) image = right2;
                break;
        }

        // Draw the pet
        if (image != null) {
            int screenX = worldX - player.worldX + player.screenX;
            int screenY = worldY - player.worldY + player.screenY;
            g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);
        }
    }

    @Override
    public void speak() {
        // AI pet's dialogue
        if (dialogues != null && dialogues.length > 0) {
            gp.ui.currentDialogue = dialogues[0];
            gp.gameState = gp.dialogueState;
        }
    }

    public void reset() {
        // Reset position to initial values
        worldX = gp.tileSize * 3;
        worldY = gp.tileSize * 3;
        direction = "down";
        currentX = worldX;
        currentY = worldY;
        
        // Reset path following state
        isFollowingPath = false;
        pathLength = 0;
        pathCounter = 0;
        shouldShowCongrats = false;
        
        // Reset animation
        spriteNum = 1;
        spriteCounter = 0;
    }
}