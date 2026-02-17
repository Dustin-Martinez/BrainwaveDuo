package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import entity.Entity;
import entity.NPC_Quiz;
import entity.NPC_Boss;

public class KeyHandler implements KeyListener, MouseListener {

    GamePanel gp;
    public boolean upPressed, downPressed, leftPressed, rightPressed, enterPressed;

    public KeyHandler(GamePanel gp) {
        this.gp = gp;
        gp.addMouseListener(this);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        // Handle key presses for all game states
        if (code == KeyEvent.VK_W) {
            upPressed = true;
        }
        if (code == KeyEvent.VK_S) {
            downPressed = true;
        }
        if (code == KeyEvent.VK_A) {
            leftPressed = true;
        }
        if (code == KeyEvent.VK_D) {
            rightPressed = true;
        }
        if (code == KeyEvent.VK_ENTER) {
            enterPressed = true;
        }

        // Title state
        if (gp.gameState == gp.titleState) {
            if (code == KeyEvent.VK_W) {
                gp.ui.commandNum--;
                if (gp.ui.commandNum < 0) {
                    gp.ui.commandNum = 2;
                }
            }
            if (code == KeyEvent.VK_S) {
                gp.ui.commandNum++;
                if (gp.ui.commandNum > 2) {
                    gp.ui.commandNum = 0;
                }
            }
            if (code == KeyEvent.VK_ENTER) {
                gp.ui.isButtonClicked = true;
                if (gp.ui.commandNum == 0) {
                    gp.stopMusic(); // Stop any current music
                    try {
                        Thread.sleep(100); // Small delay to ensure music stops
                    } catch (InterruptedException ex) {
                        ex.printStackTrace();
                    }
                    gp.gameState = gp.playState;
                    gp.loopMusic(4); // Start gameplay music
                }
                if (gp.ui.commandNum == 1) {
                    gp.gameState = gp.guideState;
                }
                if (gp.ui.commandNum == 2) {
                    System.exit(0);
                }
            }
        }
        // Guide state
        else if (gp.gameState == gp.guideState) {
            if (code == KeyEvent.VK_ESCAPE) {
                gp.gameState = gp.titleState;
            }
            // Handle guide scrolling
            if (code == KeyEvent.VK_W) {
                gp.ui.scrollGuide(-1);
            }
            if (code == KeyEvent.VK_S) {
                gp.ui.scrollGuide(1);
            }
        }
        // Play state
        else if (gp.gameState == gp.playState) {
            if (code == KeyEvent.VK_P || code == KeyEvent.VK_ESCAPE) {
                gp.gameState = gp.pauseState;
            }
        }
        // Pause state
        else if (gp.gameState == gp.pauseState) {
            if (code == KeyEvent.VK_P || code == KeyEvent.VK_ESCAPE) {
                gp.gameState = gp.playState;
            }
        }
        // Game over state
        else if (gp.gameState == gp.gameOverState) {
            if (code == KeyEvent.VK_W) {
                gp.gameOverUI.commandNum--;
                if (gp.gameOverUI.commandNum < 0) {
                    gp.gameOverUI.commandNum = 1;
                }
            }
            if (code == KeyEvent.VK_S) {
                gp.gameOverUI.commandNum++;
                if (gp.gameOverUI.commandNum > 1) {
                    gp.gameOverUI.commandNum = 0;
                }
            }
            if (code == KeyEvent.VK_ENTER) {
                if (gp.gameOverUI.commandNum == 0) {
                    // Reset game and start new game
                    gp.stopMusic(); // Stop any current music
                    try {
                        Thread.sleep(100); // Small delay to ensure music stops
                    } catch (InterruptedException ex) {
                        ex.printStackTrace();
                    }
                    gp.setupGame();
                    gp.gameState = gp.playState;
                    gp.loopMusic(4); // Start gameplay music
                }
                else if (gp.gameOverUI.commandNum == 1) {
                    System.exit(0);
                }
            }
        }
        else if (gp.gameState == gp.dialogueState) {
            // Find the NPC the player is currently interacting with
            Entity currentNPC = null;
            for (int i = 0; i < gp.npc.length; i++) {
                if (gp.npc[i] != null && 
                    Math.abs(gp.player.worldX - gp.npc[i].worldX) < gp.tileSize && 
                    Math.abs(gp.player.worldY - gp.npc[i].worldY) < gp.tileSize) {
                    currentNPC = gp.npc[i];
                    break;
                }
            }
            
            // Handle Enter key for dialogue progression
            if (code == KeyEvent.VK_ENTER) {
                if (currentNPC instanceof NPC_Boss) {
                    NPC_Boss bossNPC = (NPC_Boss)currentNPC;
                    bossNPC.speak();
                }
                else if (currentNPC instanceof NPC_Quiz) {
                    NPC_Quiz quizNPC = (NPC_Quiz)currentNPC;
                    quizNPC.speak();
                }
            }
            
            // Handle answer selection
            if (currentNPC instanceof NPC_Boss) {
                NPC_Boss bossNPC = (NPC_Boss)currentNPC;
                if (code == KeyEvent.VK_1) {
                    bossNPC.checkAnswer(1);
                }
                if (code == KeyEvent.VK_2) {
                    bossNPC.checkAnswer(2);
                }
                if (code == KeyEvent.VK_3) {
                    bossNPC.checkAnswer(3);
                }
            }
            else if (currentNPC instanceof NPC_Quiz) {
                NPC_Quiz quizNPC = (NPC_Quiz)currentNPC;
                if (code == KeyEvent.VK_1) {
                    quizNPC.checkAnswer(1);
                }
                if (code == KeyEvent.VK_2) {
                    quizNPC.checkAnswer(2);
                }
                if (code == KeyEvent.VK_3) {
                    quizNPC.checkAnswer(3);
                }
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == KeyEvent.VK_W) {
            upPressed = false;
        }
        if (code == KeyEvent.VK_S) {
            downPressed = false;
        }
        if (code == KeyEvent.VK_A) {
            leftPressed = false;
        }
        if (code == KeyEvent.VK_D) {
            rightPressed = false;
        }
        if (code == KeyEvent.VK_ENTER) {
            enterPressed = false;
            gp.ui.isButtonClicked = false;
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // Handle volume control clicks
        if (gp.gameState == gp.playState) {
            gp.ui.adjustVolume(e.getX(), e.getY());
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }
}