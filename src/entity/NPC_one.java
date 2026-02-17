package entity;

import main.GamePanel;

public class NPC_one extends Entity {

    public NPC_one(GamePanel gp) {
        super(gp);
        direction = "down";
        speed = 1;

        // Set questions and answers
        String[][] questions = {
            {"What is 2 + 2?", "1. 3", "2. 4", "3. 5"}, // Question 1
            {"What is the capital of France?", "1. London", "2. Paris", "3. Berlin"}, // Question 2
            {"What is the color of the sky?", "1. Red", "2. Green", "3. Blue"} // Question 3
        };
        int[] correctAnswers = {2, 2, 3};
        setQuestions(questions, correctAnswers); // Use the inherited method

        getImage();
    }

    public void getImage() {
        up1 = setup("/res/npc/npcOne_up1");
        up2 = setup("/res/npc/npcOne_up2");
        down1 = setup("/res/npc/npcOne_down1");
        down2 = setup("/res/npc/npcOne_down2");
        left1 = setup("/res/npc/npcOne_left1");
        left2 = setup("/res/npc/npcOne_left2");
        right1 = setup("/res/npc/npcOne_right1");
        right2 = setup("/res/npc/npcOne_right2");
    }

    @Override
    public void speak() {
        if (hasGivenReward) {
            gp.ui.currentDialogue = "You already received your reward. Goodbye!";
            gp.gameState = gp.dialogueState;
            return;
        }

        if (currentQuestionIndex >= questions.length) {
            gp.ui.currentDialogue = "You answered all questions correctly! Here's your reward.";
            giveReward();
            hasGivenReward = true;
            gp.gameState = gp.dialogueState;
            return;
        }

        // Display the current question and options
        setDialogue();
        gp.gameState = gp.dialogueState;
    }
}