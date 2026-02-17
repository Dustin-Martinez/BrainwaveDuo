package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.util.ArrayList;
import java.util.List;

public class VideoBackground {
    private List<BufferedImage> frames;
    private JPanel panel;
    private boolean isPlaying = false;
    private int currentFrame = 0;
    private Timer animationTimer;
    private static final int FRAME_DELAY = 16; // 60 FPS

    public VideoBackground(JPanel panel) {
        this.panel = panel;
        this.frames = new ArrayList<>();
    }

    public void loadFrames(String folderPath) {
        try {
            // Load all frames from the folder
            for (int i = 1; i <= 40; i++) {
                String framePath = String.format("%s/frame%03d.png", folderPath, i);
                try {
                    BufferedImage frame = ImageIO.read(getClass().getResourceAsStream(framePath));
                    if (frame != null) {
                        frames.add(frame);
                    } else {
                        System.out.println("Warning: Could not load frame " + framePath);
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Warning: Frame not found: " + framePath);
                }
            }
            
            if (frames.isEmpty()) {
                System.out.println("Error: No frames were loaded. Please check if the frames exist in: " + folderPath);
                System.out.println("Expected frames: frame001.png to frame040.png");
                return;
            }
            
            System.out.println("Successfully loaded " + frames.size() + " frames");
            
            // Set up animation timer (60 FPS)
            animationTimer = new Timer(FRAME_DELAY, e -> {
                if (isPlaying && !frames.isEmpty()) {
                    currentFrame = (currentFrame + 1) % frames.size();
                    panel.repaint();
                }
            });
            animationTimer.start();
        } catch (Exception e) {
            System.out.println("Error loading frames: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void start() {
        isPlaying = true;
    }

    public void stop() {
        isPlaying = false;
        if (animationTimer != null) {
            animationTimer.stop();
        }
    }

    public void draw(Graphics2D g2, int width, int height) {
        if (isPlaying && !frames.isEmpty()) {
            // Draw current frame
            g2.drawImage(frames.get(currentFrame), 0, 0, width, height, null);
        } else {
            // Draw a solid color background as fallback
            g2.setColor(new Color(0, 0, 0));
            g2.fillRect(0, 0, width, height);
        }
    }
} 