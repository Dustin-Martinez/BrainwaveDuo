package main;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import entity.Entity;
import entity.Player;
import object.SuperObject;
import tile.tileManager;
import entity.Ai;
import ui.GameOverUI;
import main.sound;

public class GamePanel extends JPanel implements Runnable {

    //Screen Settings
    final int originalTitleSize = 16; //16x16 for character natin
    final int scale = 3;

    public final int tileSize = originalTitleSize * scale;  //scale 48x48 tiles
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    public final int screenWidth = tileSize * maxScreenCol; // 768 pixel size of game map
    public final int screenHeight = tileSize * maxScreenRow; //576 pixel size of game map

    //world settings
    public final int maxWorldCol = 50;
    public final int maxWorldRow = 50;
    public final int worldWidth = tileSize * maxWorldCol;
        public final int worldHeight = tileSize * maxWorldRow;
    //fps
    int FPS = 60;

    tileManager tileM = new tileManager(this);
    public KeyHandler keyH = new KeyHandler(this);
    public CollisionChecker cChecker = new CollisionChecker(this);
    public AssetSetter eSetter = new AssetSetter(this);
    public UI ui = new UI(this);
    Thread gameThread;
    
    //player and npc
    public Player player = new Player(this, keyH);
    public Entity npc[] = new Entity[20];
    public Ai ai = new Ai(this,player);
    
    //objects
    public SuperObject obj[] = new SuperObject[10];

    //game state
    public int gameState;
    public final int titleState = 0;
    public final int playState = 1;
    public final int pauseState = 2;
    public final int dialogueState = 3;
    public final int gameOverState = 4;
    public final int guideState = 5;  // Add guide state

    // Add GameOverUI field
    public GameOverUI gameOverUI;

    // Add sound
    public sound music = new sound();
    public sound se = new sound();
    
    //set player's defult pos
    int playerX = 1;
    int playerY = 1;
    int playerSpeed = 4;

    public GamePanel(){

        this.setPreferredSize(new Dimension (screenWidth, screenHeight));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);

        // Initialize GameOverUI
        gameOverUI = new GameOverUI(this);

        setupGame();
    }

    public void setupGame(){
        // Reset player position and stats
        player.worldX = playerX * tileSize;
        player.worldY = playerY * tileSize;
        player.direction = "down";
        player.currentHearts = player.maxHearts;
        player.isInvulnerable = false;
        player.invulnerableTimer = 0;
        
        // Reset AI (dog) position and state
        ai.reset();
        
        // Reset NPCs
        for(int i = 0; i < npc.length; i++) {
            npc[i] = null;
        }
        
        // Reset objects
        for(int i = 0; i < obj.length; i++) {
            obj[i] = null;
        }
        
        // Reset game state and UI elements
        gameState = titleState;
        ui.messageOn = false;
        ui.message = "";
        ui.messageCounter = 0;
        ui.gameFinished = false;
        ui.currentDialogue = "";
        ui.commandNum = 0;
        ui.isButtonClicked = false;
        ui.playTime = 0;
        
        // Reset game over UI
        gameOverUI.commandNum = 0;
        gameOverUI.isButtonClicked = false;
        
        // Set up game objects and NPCs
        eSetter.setObject();
        eSetter.setNPC();
    }

    // Add sound methods
    public void playSE(int i) {
        se.setFile(i);
        se.play();
    }

    public void playMusic(int i) {
        music.stop(); // Stop any current music first
        music.setFile(i);
        music.play();
    }

    public void stopMusic() {
        music.stop();
    }

    public void loopMusic(int i) {
        music.stop(); // Stop any current music first
        music.setFile(i);
        music.loop();
    }

    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run(){
        double drawInterval = 1000000000/FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        // Start menu music when game starts
        stopMusic(); // Make sure no music is playing
        loopMusic(3); // Start menu music

        while(gameThread != null) {
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;
            if (delta >= 1){
                update();
                repaint();
                delta--;
            }
        }
    }
    public void update(){

        if(gameState == playState){
            //player
            player.update();
            ai.update();
            //npc
            for(int i = 0; i < npc.length; i++){
                if(npc[i] != null){
                    npc[i].update();
                }
            }

        }
        if(gameState == pauseState){
            //nothing
        }
    }

    public void paintComponent(Graphics g){

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;

        //TITLE SCREEN
        if (gameState == titleState) {
            ui.draw(g2);
        
        }
        //others
        else {
            tileM.draw(g2);
        
            //npc
            for(int i = 0; i < npc.length; i++) {
                if(npc[i] != null) {
                    npc[i].draw(g2);
                }
            }
            for(int i = 0; i < obj.length; i++){
                if(obj[i] != null) {
                    obj[i].draw(g2, this);
                }
            }
            player.draw(g2);
            ai.draw(g2);
            ui.draw(g2);
            
            // Draw game over UI if in game over state
            if (gameState == gameOverState) {
                gameOverUI.draw(g2);
            }
        }
        
        g2.dispose();
    }
}



