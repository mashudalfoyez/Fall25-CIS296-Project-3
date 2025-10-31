package com.example.monopoly;

public class CommunityChestCard {
    private String description;
    private Runnable action;

    public CommunityChestCard(String description, Runnable action) {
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
