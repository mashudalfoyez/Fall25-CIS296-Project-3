package com.example.monopoly;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// Handles Chance and Community Chest cards
public class CardManager {
    private List<Card> chanceCards;
    private List<Card> communityChestCards;
    private Random random;

    // Constructor
    public CardManager() {
        chanceCards = new ArrayList<>();
        communityChestCards = new ArrayList<>();
        random = new Random();
        loadCards();
    }

    // Loads all the sample cards
    private void loadCards() {
        // Chance cards
        chanceCards.add(new Card("Advance to Go (Collect $200)", 200, 0, false));
        chanceCards.add(new Card("Go to Jail! Move directly to Jail.", 0, 10, true));
        chanceCards.add(new Card("Bank pays you dividend of $50", 50, -1, false));
        chanceCards.add(new Card("Pay poor tax of $15", -15, -1, false));

        // Community Chest cards
        communityChestCards.add(new Card("Doctor’s fee. Pay $50.", -50, -1, false));
        communityChestCards.add(new Card("From sale of stock you get $45.", 45, -1, false));
        communityChestCards.add(new Card("You inherit $100.", 100, -1, false));
        communityChestCards.add(new Card("Go to Jail! Move directly to Jail.", 0, 10, true));
    }

    // Get a random Chance card
    public Card drawChanceCard() {
        return chanceCards.get(random.nextInt(chanceCards.size()));
    }

    // Get a random Community Chest card
    public Card drawCommunityChestCard() {
        return communityChestCards.get(random.nextInt(communityChestCards.size()));
    }
}
