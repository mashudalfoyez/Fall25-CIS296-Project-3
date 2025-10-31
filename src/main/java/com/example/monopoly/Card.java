package com.example.monopoly;

// Public class for Chance or Community Chest cards
public class Card {
    private String description;
    private int moneyEffect;   // Positive = gain money, Negative = pay money
    private int moveTo;        // Move player to specific board position (-1 if not used)
    private boolean goToJail;  // True if this card sends player to jail

    // Constructor
    public Card(String description, int moneyEffect, int moveTo, boolean goToJail) {
        this.description = description;
        this.moneyEffect = moneyEffect;
        this.moveTo = moveTo;
        this.goToJail = goToJail;
    }
    public Card(String bankPaysYouDividend, int moneyEffect, int moveTo) {
    }

    // Getters
    public String getDescription() {
        return description;
    }

    public int getMoneyEffect() {
        return moneyEffect;
    }

    public int getMoveTo() {
        return moveTo;
    }

    public boolean isGoToJail() {
        return goToJail;
    }

    public int getMoveEffect() {
        return 0;
    }
}
