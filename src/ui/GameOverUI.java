package ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.BasicStroke;
import main.GamePanel;

public class GameOverUI {
    GamePanel gp;
    Graphics2D g2;
    Font titleFont, menuFont;
    public int commandNum = 0;
    public boolean isButtonClicked = false;

    public GameOverUI(GamePanel gp) {
        this.gp = gp;
        titleFont = new Font("Purisa Bold", Font.BOLD, 60);
        menuFont = new Font("Purisa Bold", Font.PLAIN, 30);
    }

    public void draw(Graphics2D g2) {
        this.g2 = g2;
        
        // Semi-transparent black background with gradient
        for(int i = 0; i < gp.screenHeight; i++) {
            float alpha = 0.7f - (float)i / gp.screenHeight * 0.3f;
            g2.setColor(new Color(0, 0, 0, (int)(alpha * 255)));
            g2.drawLine(0, i, gp.screenWidth, i);
        }

        // Draw decorative background elements
        g2.setColor(new Color(255, 0, 0, 20));
        for(int i = 0; i < 5; i++) {
            int size = gp.tileSize * (i + 1) * 2;
            int x = gp.screenWidth / 2 - size / 2;
            int y = gp.screenHeight / 2 - size / 2;
            g2.fillOval(x, y, size, size);
        }

        // Game Over text with enhanced glow effect
        g2.setFont(titleFont);
        String text = "GAME OVER";
        int x = getXforCenteredText(text);
        int y = gp.tileSize * 2;

        // Draw outer glow
        g2.setColor(new Color(255, 0, 0, 50));
        for(int i = 0; i < 5; i++) {
            g2.drawString(text, x - i, y - i);
            g2.drawString(text, x + i, y - i);
            g2.drawString(text, x - i, y + i);
            g2.drawString(text, x + i, y + i);
        }
        // Draw inner glow
        g2.setColor(new Color(255, 0, 0, 100));
        for(int i = 0; i < 3; i++) {
            g2.drawString(text, x - i, y - i);
            g2.drawString(text, x + i, y - i);
            g2.drawString(text, x - i, y + i);
            g2.drawString(text, x + i, y + i);
        }
        // Draw main text
        g2.setColor(Color.RED);
        g2.drawString(text, x, y);

        // Different messages based on how the game ended
        g2.setFont(menuFont);
        int messageY = y + gp.tileSize * 1;
        if (gp.player.currentHearts <= 0) {
            text = "You've Lost All Your Hearts!";
            g2.setColor(new Color(255, 0, 0, 50));
            for(int i = 0; i < 3; i++) {
                g2.drawString(text, x - i, messageY - i);
                g2.drawString(text, x + i, messageY - i);
                g2.drawString(text, x - i, messageY + i);
                g2.drawString(text, x + i, messageY + i);
            }
            g2.setColor(Color.RED);
            g2.drawString(text, x, messageY);
        } else {
            text = "Congratulations! You've Defeated the Boss!";
            g2.setColor(new Color(255, 215, 0, 50));
            for(int i = 0; i < 3; i++) {
                g2.drawString(text, x - i, messageY - i);
                g2.drawString(text, x + i, messageY - i);
                g2.drawString(text, x - i, messageY + i);
                g2.drawString(text, x + i, messageY + i);
            }
            g2.setColor(new Color(255, 215, 0));
            g2.drawString(text, x, messageY);
        }

        // Menu options with enhanced styling
        y += gp.tileSize * 2;
        
        // Play Again option
        text = "Play Again";
        x = getXforCenteredText(text);
        if (commandNum == 0) {
            // Draw option glow when selected
            g2.setColor(new Color(255, 215, 0, 50));
            for(int i = 0; i < 3; i++) {
                g2.drawString(text, x - i, y - i);
                g2.drawString(text, x + i, y - i);
                g2.drawString(text, x - i, y + i);
                g2.drawString(text, x + i, y + i);
            }
            g2.setColor(new Color(255, 215, 0));
            g2.drawString(">", x - gp.tileSize, y);
        } else {
            g2.setColor(Color.WHITE);
        }
        g2.drawString(text, x, y);

        // Quit option
        y += gp.tileSize * 0.8;
        text = "Quit";
        x = getXforCenteredText(text);
        if (commandNum == 1) {
            // Draw option glow when selected
            g2.setColor(new Color(255, 215, 0, 50));
            for(int i = 0; i < 3; i++) {
                g2.drawString(text, x - i, y - i);
                g2.drawString(text, x + i, y - i);
                g2.drawString(text, x - i, y + i);
                g2.drawString(text, x + i, y + i);
            }
            g2.setColor(new Color(255, 215, 0));
            g2.drawString(">", x - gp.tileSize, y);
        } else {
            g2.setColor(Color.WHITE);
        }
        g2.drawString(text, x, y);

        // Draw decorative elements
        // Draw animated skull
        g2.setColor(new Color(255, 0, 0, 150));
        g2.setFont(menuFont.deriveFont(40F));
        g2.drawString("💀", gp.screenWidth / 2 - 20, gp.screenHeight / 2 - gp.tileSize * 3);

        // Draw decorative lines with gradient
        g2.setStroke(new BasicStroke(2));
        int lineY = gp.screenHeight / 2 - gp.tileSize * 2;
        for(int i = 0; i < 3; i++) {
            float alpha = 0.3f - (float)i / 3 * 0.2f;
            g2.setColor(new Color(255, 215, 0, (int)(alpha * 255)));
            g2.drawLine(gp.tileSize * 2, lineY + i, gp.screenWidth - gp.tileSize * 2, lineY + i);
        }
        
        lineY = gp.screenHeight / 2 + gp.tileSize * 2;
        for(int i = 0; i < 3; i++) {
            float alpha = 0.3f - (float)i / 3 * 0.2f;
            g2.setColor(new Color(255, 215, 0, (int)(alpha * 255)));
            g2.drawLine(gp.tileSize * 2, lineY - i, gp.screenWidth - gp.tileSize * 2, lineY - i);
        }

        // Draw controls hint with glow
        g2.setColor(new Color(255, 255, 255, 100));
        g2.setFont(menuFont.deriveFont(16F));
        text = "Use ↑↓ to select, ENTER to confirm";
        x = getXforCenteredText(text);
        g2.drawString(text, x, (int)(gp.screenHeight - gp.tileSize * 0.8));

        // Draw corner decorations
        int cornerSize = 15;
        g2.setColor(new Color(255, 215, 0, 150));
        g2.setStroke(new BasicStroke(2));
        
        // Top-left corner
        g2.drawLine(gp.tileSize, gp.tileSize, gp.tileSize + cornerSize, gp.tileSize);
        g2.drawLine(gp.tileSize, gp.tileSize, gp.tileSize, gp.tileSize + cornerSize);
        
        // Top-right corner
        g2.drawLine(gp.screenWidth - gp.tileSize - cornerSize, gp.tileSize, gp.screenWidth - gp.tileSize, gp.tileSize);
        g2.drawLine(gp.screenWidth - gp.tileSize, gp.tileSize, gp.screenWidth - gp.tileSize, gp.tileSize + cornerSize);
        
        // Bottom-left corner
        g2.drawLine(gp.tileSize, gp.screenHeight - gp.tileSize, gp.tileSize + cornerSize, gp.screenHeight - gp.tileSize);
        g2.drawLine(gp.tileSize, gp.screenHeight - gp.tileSize - cornerSize, gp.tileSize, gp.screenHeight - gp.tileSize);
        
        // Bottom-right corner
        g2.drawLine(gp.screenWidth - gp.tileSize - cornerSize, gp.screenHeight - gp.tileSize, gp.screenWidth - gp.tileSize, gp.screenHeight - gp.tileSize);
        g2.drawLine(gp.screenWidth - gp.tileSize, gp.screenHeight - gp.tileSize - cornerSize, gp.screenWidth - gp.tileSize, gp.screenHeight - gp.tileSize);
    }

    public int getXforCenteredText(String text) {
        int length = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        int x = gp.screenWidth / 2 - length / 2;
        return x;
    }
} 