package main;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.text.DecimalFormat;
import javax.imageio.ImageIO;
import ui.VideoBackground;

public class UI {

    GamePanel gp;
    Graphics2D g2;
    Font arial_40, arial_80B;
    public boolean messageOn = false;
    public String message = "";
    int messageCounter = 0;
    public boolean gameFinished = false;
    public String currentDialogue = "";
    public int commandNum = 0; // Tracks the selected menu button
    public boolean isButtonClicked = false; // Tracks if a button is currently clicked
    public int guideState = 4;  // Game state for guide screen

    double playTime;
    DecimalFormat dFormat = new DecimalFormat("#0.00");

    // Button images
    BufferedImage newGameNormal, newGameClicked;
    BufferedImage loadGameNormal, loadGameClicked;
    BufferedImage quitNormal, quitClicked;
    BufferedImage guideNormal, guideClicked;  // Guide button images

    // Heart images
    BufferedImage fullHeart, halfHeart, emptyHeart;
    // Key image for UI
    BufferedImage keyImage;

    // Video background
    private VideoBackground videoBackground;

    // Add these variables at the top of the UI class with other variables
    private int guideScrollOffset = 0;
    private int maxGuideScroll = 0;
    private static final int SCROLL_SPEED = 30;

    public UI(GamePanel gp) {
        this.gp = gp;

        arial_40 = new Font("Arial", Font.PLAIN, 40);  // Normal Arial with size 40
        arial_80B = new Font("Arial", Font.PLAIN, 80);

        // Initialize video background
        videoBackground = new VideoBackground(gp);
        videoBackground.loadFrames("/res/interfaceImage/frames/");
        videoBackground.start();

        // Load button images
        try {
            newGameNormal = ImageIO.read(getClass().getResourceAsStream("/res/interfaceImage/play1.png"));
            newGameClicked = ImageIO.read(getClass().getResourceAsStream("/res/interfaceImage/play2.png"));
            guideNormal = ImageIO.read(getClass().getResourceAsStream("/res/interfaceImage/guide1.png"));
            guideClicked = ImageIO.read(getClass().getResourceAsStream("/res/interfaceImage/guide2.png"));
            quitNormal = ImageIO.read(getClass().getResourceAsStream("/res/interfaceImage/exit1.png"));
            quitClicked = ImageIO.read(getClass().getResourceAsStream("/res/interfaceImage/exit2.png")); 
            
            // Load heart images
            fullHeart = ImageIO.read(getClass().getResourceAsStream("/res/interfaceImage/fullheart.png"));
            halfHeart = ImageIO.read(getClass().getResourceAsStream("/res/interfaceImage/halfheart.png"));
            emptyHeart = ImageIO.read(getClass().getResourceAsStream("/res/interfaceImage/emptyheart.png"));
            
            // Load key image
            keyImage = ImageIO.read(getClass().getResourceAsStream("/res/objects/key1.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showMessage(String text) {
        message = text;
        messageOn = true;
    }

    public void draw(Graphics2D g2) {
        this.g2 = g2;
        g2.setFont(arial_40);
        g2.setColor(Color.WHITE);

        // Title state
        if (gp.gameState == gp.titleState) {
            drawTitleScreen();
        }
        // Guide state
        else if (gp.gameState == gp.guideState) {
            drawGuideScreen();
        }
        // Play state
        else if (gp.gameState == gp.playState) {
            drawHearts();
            drawKeyCount();
            // Display play time
            playTime += (double) 1 / 60;
            String text = "Time: " + dFormat.format(playTime);
            int x = 10;
            int y = 50;
            g2.drawString(text, x, y);
        }
        // Pause state
        else if (gp.gameState == gp.pauseState) {
            drawHearts();
            drawKeyCount();
            drawPauseScreen();
        }
        // Dialogue state
        else if (gp.gameState == gp.dialogueState) {
            drawDialogueScreen();
        }

        // Draw volume control except in game over state
        if (gp.gameState != gp.gameOverState) {
            drawVolumeControl(g2);
        }
    }

    public void drawTitleScreen() {
        // Draw video background
        videoBackground.draw(g2, gp.screenWidth, gp.screenHeight);
    
        // Player character image
        int x = gp.screenWidth / 2 - (gp.tileSize * 2) / 2;
        int y = gp.tileSize * 3;
        g2.drawImage(gp.player.down1, x, y, gp.tileSize * 2, gp.tileSize * 2, null);
    
        // Menu buttons with hover effect
        int buttonWidth = 140;
        int buttonHeight = 50;
        Font arrowFont = g2.getFont().deriveFont(Font.BOLD, 25F);
        g2.setFont(arrowFont);
    
        // NEW GAME button
        x = gp.screenWidth / 2 - buttonWidth / 2;
        y += gp.tileSize * 2.5;
        if (commandNum == 0) {
            if (isButtonClicked) {
                g2.drawImage(newGameClicked, x, y, buttonWidth, buttonHeight, null);
            } else {
                g2.drawImage(newGameNormal, x, y, buttonWidth, buttonHeight, null);
            }
            g2.setColor(Color.WHITE);
            g2.drawString(">", x - 20, y + buttonHeight / 2 + 10);
        } else {
            g2.drawImage(newGameNormal, x, y, buttonWidth, buttonHeight, null);
        }
    
        // LOAD GAME button
        y += buttonHeight + 10;
        if (commandNum == 1) {
            if (isButtonClicked) {
                g2.drawImage(guideClicked, x, y, buttonWidth, buttonHeight, null);
            } else {
                g2.drawImage(guideNormal, x, y, buttonWidth, buttonHeight, null);
            }
            g2.setColor(Color.WHITE);
            g2.drawString(">", x - 20, y + buttonHeight / 2 + 10);
        } else {
            g2.drawImage(guideNormal, x, y, buttonWidth, buttonHeight, null);
        }
    
        // QUIT button
        y += buttonHeight + 10;
        if (commandNum == 2) {
            if (isButtonClicked) {
                g2.drawImage(quitClicked, x, y, buttonWidth, buttonHeight, null);
            } else {
                g2.drawImage(quitNormal, x, y, buttonWidth, buttonHeight, null);
            }
            g2.setColor(Color.WHITE);
            g2.drawString(">", x - 20, y + buttonHeight / 2 + 10);
        } else {
            g2.drawImage(quitNormal, x, y, buttonWidth, buttonHeight, null);
        }
    }

    public void drawGuideScreen() {
        // Semi-transparent black background with gradient
        for(int i = 0; i < gp.screenHeight; i++) {
            float alpha = 0.7f - (float)i / gp.screenHeight * 0.3f;
            g2.setColor(new Color(0, 0, 0, (int)(alpha * 255)));
            g2.drawLine(0, i, gp.screenWidth, i);
        }

        // Guide window with enhanced border
        int x = gp.tileSize * 2;
        int y = gp.tileSize / 2;
        int width = gp.screenWidth - (gp.tileSize * 4);
        int height = gp.screenHeight - (gp.tileSize * 2);
        
        // Draw outer glow effect
        g2.setColor(new Color(255, 215, 0, 50));
        for(int i = 0; i < 3; i++) {
            g2.fillRect(x - i, y - i, width + i*2, height + i*2);
        }
        
        // Draw main window
        drawSubWindow(x, y, width, height);

        // Draw decorative corners
        int cornerSize = 15;
        g2.setColor(new Color(255, 215, 0));
        g2.setStroke(new BasicStroke(2));
        
        // Top-left corner
        g2.drawLine(x, y, x + cornerSize, y);
        g2.drawLine(x, y, x, y + cornerSize);
        // Top-right corner
        g2.drawLine(x + width - cornerSize, y, x + width, y);
        g2.drawLine(x + width, y, x + width, y + cornerSize);
        // Bottom-left corner
        g2.drawLine(x, y + height, x + cornerSize, y + height);
        g2.drawLine(x, y + height, x, y + height - cornerSize);
        // Bottom-right corner
        g2.drawLine(x + width - cornerSize, y + height, x + width, y + height);
        g2.drawLine(x + width, y + height - cornerSize, x + width, y + height);

        // Guide title with glow effect
        g2.setFont(arial_80B.deriveFont(60F));
        g2.setColor(new Color(255, 215, 0, 100));
        String text = "GAME GUIDE";
        x = getXforCenteredText(text);
        y += gp.tileSize * 1.5;
        g2.drawString(text, x + 2, y + 2); // Shadow effect
        g2.setColor(new Color(255, 215, 0));
        g2.drawString(text, x, y);

        // Guide content with enhanced styling
        g2.setFont(arial_40.deriveFont(24F));
        x = gp.tileSize * 3;
        y += gp.tileSize * 1.5;
        
        // Add your guide content here
        String[] guideContent = {
            "Brainwave Duo combines fun",
            "and learning in a unique way,",
            "offering an engaging gaming ",
            "experience that makes education.",
            "The game covers key topics",
            " such as basic algorithms,",
            " computer components, and",
            "\"odd one out\" challenges. ",
            "Play, learn, and grow all at once!",
            "",
            "CONTROLS:",
            "W - To move forward",
            "S - To move backward",
            "A -  To move left",
            "D - To move right",
            "1 2 3 - To answer Questions",
            "P - To Pause game",
            "Enter - To submit answer, and to tap buttons",
            " and dialouges",
            "Cursor - to navigate the sound depending on how low or high the sound is",
            "",
            "Game Tips:",
            "1. Collect keys to unlock doors",
            "2. Complete quests to progress",
            "",
            "Objective:",
            "Complete all challenges and defeat the boss",
            "to save your world!"
        };

        // Calculate total height needed for content
        int totalHeight = guideContent.length * (gp.tileSize * 2/3);
        maxGuideScroll = Math.max(0, totalHeight - (height - gp.tileSize * 5)); // Added more padding

        // Draw content with proper spacing and scrolling
        int lineHeight = gp.tileSize * 2/3;
        int startY = y;
        for (String line : guideContent) {
            int currentY = y - guideScrollOffset;
            
            // Skip if line is above visible area
            if (currentY > gp.screenHeight - gp.tileSize * 3) {
                y += lineHeight;
                continue;
            }
            // Skip if line is below visible area
            if (currentY < gp.tileSize * 3) {
                y += lineHeight;
                continue;
            }

            if (line.startsWith("Controls:") || line.startsWith("Game Tips:") || line.startsWith("Objective:")) {
                // Section headers with glow effect
                g2.setColor(new Color(255, 215, 0, 100));
                g2.setFont(arial_40.deriveFont(Font.BOLD, 26F));
                g2.drawString(line, x + 2, currentY + 2); // Shadow
                g2.setColor(new Color(255, 215, 0));
                g2.drawString(line, x, currentY);
            } else if (line.isEmpty()) {
                // Empty lines for spacing
                y += lineHeight / 2;
            } else {
                // Regular content without shadow
                g2.setColor(Color.WHITE);
                g2.setFont(arial_40.deriveFont(24F));
                g2.drawString(line, x, currentY);
            }
            y += lineHeight;
        }

        // Draw scroll indicator with animation
        g2.setColor(new Color(255, 255, 255, 150));
        g2.setFont(arial_40.deriveFont(Font.BOLD, 18F));
        String scrollText = "Use W/S to scroll     Press ESC to return to menu";
        x = getXforCenteredText(scrollText);
        g2.drawString(scrollText, x, gp.screenHeight - gp.tileSize);

        // Draw decorative scroll arrows
        int arrowY = gp.screenHeight - gp.tileSize * 2;
        g2.setColor(new Color(255, 215, 0, 150));
        g2.setFont(arial_40.deriveFont(20F));
        g2.drawString("▲", x - 50, arrowY);
        g2.drawString("▼", x + 50, arrowY);
    }

    public void drawPauseScreen() {
        // Semi-transparent black background
        g2.setColor(new Color(0, 0, 0, 150)); // Adjust transparency (0-255)
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        // Draw "PAUSED" text
        g2.setFont(arial_80B); // Use a larger font for the pause screen
        g2.setColor(Color.WHITE);
        String text = "PAUSED";
        int x = getXforCenteredText(text);
        int y = gp.screenHeight / 2;
        g2.drawString(text, x, y);
    }

    public void drawDialogueScreen() {
        // Window dimensions
        int x = gp.tileSize * 2;
        int y = gp.screenHeight - gp.tileSize * 5; // Position at bottom of screen
        int width = gp.screenWidth - (gp.tileSize * 4);
        int height = gp.tileSize * 4;

        // Draw outer glow effect
        g2.setColor(new Color(255, 215, 0, 50));
        for(int i = 0; i < 3; i++) {
            g2.fillRect(x - i, y - i, width + i*2, height + i*2);
        }

        // Draw main window with enhanced styling
        drawSubWindow(x, y, width, height);

        // Draw decorative corners
        int cornerSize = 15;
        g2.setColor(new Color(255, 215, 0));
        g2.setStroke(new BasicStroke(2));
        
        // Top-left corner
        g2.drawLine(x, y, x + cornerSize, y);
        g2.drawLine(x, y, x, y + cornerSize);
        // Top-right corner
        g2.drawLine(x + width - cornerSize, y, x + width, y);
        g2.drawLine(x + width, y, x + width, y + cornerSize);
        // Bottom-left corner
        g2.drawLine(x, y + height, x + cornerSize, y + height);
        g2.drawLine(x, y + height, x, y + height - cornerSize);
        // Bottom-right corner
        g2.drawLine(x + width - cornerSize, y + height, x + width, y + height);
        g2.drawLine(x + width, y + height - cornerSize, x + width, y + height);

        // Set initial font size
        float fontSize = 20F;
        g2.setFont(arial_40.deriveFont(fontSize));
        x += gp.tileSize;
        y += gp.tileSize;

        // Split the current dialogue into lines and handle word wrapping
        if (currentDialogue != null && !currentDialogue.isEmpty()) {
            String[] lines = currentDialogue.split("\n");
            int maxWidth = width - (gp.tileSize * 2); // Maximum width for text
            int lineHeight = 25; // Initial line height
            int maxLines = (height - gp.tileSize * 2) / lineHeight; // Maximum number of lines that can fit

            // Calculate total lines needed and adjust font size if necessary
            int totalLines = 0;
            boolean needsResize = false;
            do {
                totalLines = 0;
                for (String line : lines) {
                    String[] words = line.split(" ");
                    String currentLine = "";
                    for (String word : words) {
                        String testLine = currentLine + (currentLine.isEmpty() ? "" : " ") + word;
                        int textWidth = g2.getFontMetrics().stringWidth(testLine);
                        if (textWidth > maxWidth) {
                            totalLines++;
                            currentLine = word;
                        } else {
                            currentLine = testLine;
                        }
                    }
                    if (!currentLine.isEmpty()) {
                        totalLines++;
                    }
                }
                if (totalLines > maxLines && fontSize > 12F) {
                    fontSize -= 1F;
                    g2.setFont(arial_40.deriveFont(fontSize));
                    lineHeight = (int)(lineHeight * 0.9); // Reduce line height proportionally
                    maxLines = (height - gp.tileSize * 2) / lineHeight;
                    needsResize = true;
                } else {
                    needsResize = false;
                }
            } while (needsResize);

            // Draw text with proper spacing
            int currentLine = 0;
            for (String line : lines) {
                String[] words = line.split(" ");
                String currentText = "";
                
                for (String word : words) {
                    String testLine = currentText + (currentText.isEmpty() ? "" : " ") + word;
                    int textWidth = g2.getFontMetrics().stringWidth(testLine);
                    
                    if (textWidth > maxWidth) {
                        if (currentLine < maxLines) {
                            g2.setColor(Color.WHITE);
                            g2.drawString(currentText, x, y + (currentLine * lineHeight));
                        }
                        currentLine++;
                        currentText = word;
                    } else {
                        currentText = testLine;
                    }
                }
                
                if (!currentText.isEmpty() && currentLine < maxLines) {
                    g2.setColor(Color.WHITE);
                    g2.drawString(currentText, x, y + (currentLine * lineHeight));
                    currentLine++;
                }
            }

            // Add prompt based on dialogue type
            y = gp.screenHeight - gp.tileSize * 2;
            g2.setColor(new Color(255, 215, 0));
            g2.setFont(arial_40.deriveFont(Font.BOLD, 18F));
            
            String prompt;
            if (currentDialogue.contains("1.") || currentDialogue.contains("2.") || currentDialogue.contains("3.")) {
                prompt = "Press 1, 2, or 3 to choose...";
            } else if (currentDialogue.contains("Yes") || currentDialogue.contains("No")) {
                prompt = "Press Y/N to choose...";
            } else if (currentDialogue.contains("Continue") || currentDialogue.contains("Next")) {
                prompt = "Press SPACE to continue...";
            } else {
                prompt = "Press ENTER to continue...";
            }
            
            int promptX = x + (maxWidth - g2.getFontMetrics().stringWidth(prompt)) / 2;
            g2.drawString(prompt, promptX, y);
        }
    }

    public void drawSubWindow(int x, int y, int width, int height) {
        // Draw main window background
        Color backgroundColor = new Color(0, 0, 0, 200);
        g2.setColor(backgroundColor);
        g2.fillRect(x, y, width, height);

        // Draw pixel-style border
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(2));
        g2.drawRect(x, y, width, height);

        // Draw inner border
        g2.setColor(new Color(100, 100, 100));
        g2.drawRect(x + 2, y + 2, width - 4, height - 4);

        // Draw corner decorations
        int cornerSize = 10;
        g2.setColor(Color.WHITE);
        // Top-left corner
        g2.drawLine(x, y, x + cornerSize, y);
        g2.drawLine(x, y, x, y + cornerSize);
        // Top-right corner
        g2.drawLine(x + width - cornerSize, y, x + width, y);
        g2.drawLine(x + width, y, x + width, y + cornerSize);
        // Bottom-left corner
        g2.drawLine(x, y + height, x + cornerSize, y + height);
        g2.drawLine(x, y + height, x, y + height - cornerSize);
        // Bottom-right corner
        g2.drawLine(x + width - cornerSize, y + height, x + width, y + height);
        g2.drawLine(x + width, y + height - cornerSize, x + width, y + height);
    }

    public int getXforCenteredText(String text) {
        int length = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        int x = gp.screenWidth / 2 - length / 2;
        return x;
    }

    public void drawHearts() {
        int x = gp.tileSize/2;
        int y = gp.tileSize * 2; // Moved down below the time display
        int i = 0;
        
        // Draw current hearts
        while(i < gp.player.currentHearts) {
            g2.drawImage(fullHeart, x, y, gp.tileSize, gp.tileSize, null); // Doubled the size
            x += gp.tileSize; // Adjusted spacing to match new size
            i++;
        }
        
        // Draw empty hearts
        while(i < gp.player.maxHearts) {
            g2.drawImage(emptyHeart, x, y, gp.tileSize, gp.tileSize, null); // Doubled the size
            x += gp.tileSize; // Adjusted spacing to match new size
            i++;
        }
    }

    public void drawKeyCount() {
        int x = gp.tileSize/2;
        int y = gp.tileSize * 3; // Position below hearts
        
        // Draw key icon using our own keyImage
        if (keyImage != null) {
            g2.drawImage(keyImage, x, y, gp.tileSize, gp.tileSize, null);
        }
        
        // Draw key count with effects
        g2.setFont(arial_40.deriveFont(30f));
        String keyCount = "x " + gp.player.hasKey;
        
        // If player has enough keys for Door3 (4 keys)
        if (gp.player.hasKey >= 4) {
            // Draw enhanced glow effect
            g2.setColor(new Color(255, 215, 0, 200));
            for(int i = 0; i < 5; i++) {
                g2.drawString(keyCount, x + gp.tileSize + 2 + i, y + gp.tileSize/2 + i);
                g2.drawString(keyCount, x + gp.tileSize + 2 - i, y + gp.tileSize/2 + i);
                g2.drawString(keyCount, x + gp.tileSize + 2 + i, y + gp.tileSize/2 - i);
                g2.drawString(keyCount, x + gp.tileSize + 2 - i, y + gp.tileSize/2 - i);
            }
            // Draw main text in bright gold
            g2.setColor(new Color(255, 255, 0));
        }
        // If player has enough keys for Door2 (3 keys)
        else if (gp.player.hasKey >= 3) {
            // Draw special glow effect
            g2.setColor(new Color(255, 215, 0, 150));
            for(int i = 0; i < 4; i++) {
                g2.drawString(keyCount, x + gp.tileSize + 2 + i, y + gp.tileSize/2 + i);
                g2.drawString(keyCount, x + gp.tileSize + 2 - i, y + gp.tileSize/2 + i);
                g2.drawString(keyCount, x + gp.tileSize + 2 + i, y + gp.tileSize/2 - i);
                g2.drawString(keyCount, x + gp.tileSize + 2 - i, y + gp.tileSize/2 - i);
            }
            // Draw main text in bright gold
            g2.setColor(new Color(255, 223, 0));
        }
        // If player has enough keys for regular door (2 keys)
        else if (gp.player.hasKey >= 2) {
            // Draw regular golden glow
            g2.setColor(new Color(255, 215, 0, 100));
            for(int i = 0; i < 3; i++) {
                g2.drawString(keyCount, x + gp.tileSize + 2 + i, y + gp.tileSize/2 + i);
                g2.drawString(keyCount, x + gp.tileSize + 2 - i, y + gp.tileSize/2 + i);
                g2.drawString(keyCount, x + gp.tileSize + 2 + i, y + gp.tileSize/2 - i);
                g2.drawString(keyCount, x + gp.tileSize + 2 - i, y + gp.tileSize/2 - i);
            }
            // Draw main text in gold
            g2.setColor(new Color(255, 215, 0));
        } else {
            // Draw main text in white
            g2.setColor(Color.WHITE);
        }
        g2.drawString(keyCount, x + gp.tileSize + 2, y + gp.tileSize/2);
    }

    // Add this method to handle scrolling
    public void scrollGuide(int direction) {
        if (direction > 0) { // Scrolling down
            guideScrollOffset = Math.min(maxGuideScroll, guideScrollOffset + SCROLL_SPEED);
        } else if (direction < 0) { // Scrolling up
            guideScrollOffset = Math.max(0, guideScrollOffset - SCROLL_SPEED);
        }
    }

    public void drawVolumeControl(Graphics2D g2) {
        // Only draw volume control in play state
        if (gp.gameState == gp.playState) {
            final int width = gp.tileSize * 3;
            final int height = gp.tileSize/2;
            final int x = gp.screenWidth - width - gp.tileSize/2; // Move to right side
            final int y = gp.tileSize/2;
            
            // Draw volume bar background
            g2.setColor(new Color(0, 0, 0, 128));
            g2.fillRect(x, y, width, height);
            
            // Draw volume level
            float volume = gp.se.getCurrentVolume();
            // Convert from dB (-80 to 6) to percentage (0 to 1)
            float percentage = (volume + 80) / 86f;
            int barWidth = (int)(width * percentage);
            
            // Draw volume bar
            g2.setColor(new Color(255, 255, 255, 200));
            g2.fillRect(x, y, barWidth, height);
            
            // Draw volume text on the left side of the bar
            g2.setFont(g2.getFont().deriveFont(Font.BOLD, 14F));
            g2.setColor(Color.WHITE);
            String volumeText = "Volume: " + Math.round(percentage * 100) + "%";
            int textX = x - g2.getFontMetrics().stringWidth(volumeText) - 10; // Position text to left of bar
            g2.drawString(volumeText, textX, y + height - 5);
        }
    }

    public void adjustVolume(int mouseX, int mouseY) {
        final int width = gp.tileSize * 3;
        final int height = gp.tileSize/2;
        final int x = gp.screenWidth - width - gp.tileSize/2; // Match the new position
        final int y = gp.tileSize/2;

        // Check if click is within volume bar bounds
        if (mouseX >= x && mouseX <= x + width &&
            mouseY >= y && mouseY <= y + height) {
            
            // Calculate new volume based on click position
            float percentage = (float)(mouseX - x) / width;
            // Convert percentage (0 to 1) to dB (-80 to 6)
            float newVolume = (percentage * 86f) - 80f;
            
            // Set new volume
            gp.se.setVolume(newVolume);
            gp.music.setVolume(newVolume);
        }
    }
}