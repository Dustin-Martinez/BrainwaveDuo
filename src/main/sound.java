package main;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import java.net.URL;

public class sound {
    Clip clip;
    URL soundURL[] = new URL[30];
    FloatControl volumeControl;
    private float currentVolume = -10.0f; // Default volume

    public sound() {
        // Simplified sound setup
        soundURL[0] = getClass().getResource("/res/sounds/walking.wav");
        soundURL[1] = getClass().getResource("/res/sounds/gameOver.wav");
        soundURL[2] = getClass().getResource("/res/sounds/keys.wav");
        soundURL[3] = getClass().getResource("/res/sounds/backgroundmenu.wav"); // Menu background music
        soundURL[4] = getClass().getResource("/res/sounds/actualmusic.wav"); // Gameplay background music
        soundURL[5] = getClass().getResource("/res/sounds/door.wav"); // Door opening sound
    }

    public void setFile(int i) {
        try {
            if (soundURL[i] == null) {
                System.out.println("Warning: Sound file at index " + i + " not found");
                return;
            }
            
            System.out.println("Loading sound file at index: " + i); // Debug log
            
            // Stop and clean up any existing clip
            if (clip != null) {
                clip.stop();
                clip.close();
            }
            
            AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
            clip = AudioSystem.getClip();
            clip.open(ais);
            
            // Get volume control
            volumeControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            setVolume(currentVolume);
            
            System.out.println("Successfully loaded sound file at index: " + i); // Debug log
            
        } catch(Exception e) {
            System.out.println("Error loading sound at index " + i + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void setVolume(float volume) {
        try {
            if (volumeControl != null) {
                // Clamp volume between -80.0f (silent) and 6.0f (max volume)
                currentVolume = Math.max(-80.0f, Math.min(6.0f, volume));
                volumeControl.setValue(currentVolume);
            }
        } catch (Exception e) {
            System.out.println("Error setting volume: " + e.getMessage());
        }
    }

    public float getCurrentVolume() {
        return currentVolume;
    }

    public void play() {
        try {
            if (clip != null) {
                clip.setFramePosition(0);
                clip.start();
                System.out.println("Playing sound..."); // Debug log
            } else {
                System.out.println("Warning: Attempted to play null clip"); // Debug log
            }
        } catch(Exception e) {
            System.out.println("Error playing sound: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void loop() {
        try {
            if (clip != null) {
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            }
        } catch(Exception e) {
            System.out.println("Error looping sound: " + e.getMessage());
        }
    }

    public void stop() {
        try {
            if (clip != null) {
                clip.stop();
                clip.setFramePosition(0); // Reset position
            }
        } catch(Exception e) {
            System.out.println("Error stopping sound: " + e.getMessage());
        }
    }
}
