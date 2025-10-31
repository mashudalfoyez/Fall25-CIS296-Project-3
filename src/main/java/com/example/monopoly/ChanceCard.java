package com.example.monopoly;

public class ChanceCard {
    private String description;
    private Runnable action;

    public ChanceCard(String description, Runnable action) {
        this.description = description;
        this.action = action;
    }

    public String getDescription() {
        return description;
    }

    public void applyEffect() {
        if (action != null) action.run();
    }
}
