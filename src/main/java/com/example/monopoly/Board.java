package com.example.monopoly;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


// public class for Board
public class Board {
    private List<Property> boardAllSpace;
    private List<Player> allPlayers;
    private List<Card> chanceCards;
    private List<Card> communityChestCards;
private Random random = new Random();
    private final int boardSize = 40;

    // board with 40 spaces and other properties
    public Board() {
        boardAllSpace = new ArrayList<>(40);
        allPlayers = new ArrayList<>();

        // Using for loop
        for (int board = 0; board < boardSize; board++) {
            boardAllSpace.add(null); // default as empty
        }

        // Here adding some sample of the properties
        boardAllSpace.set(1, new Property("Hamtramck Avenue", 123, 2));
        boardAllSpace.set(3, new Property("Detroit Avenue", 123, 4));
        boardAllSpace.set(6, new Property("Highland Park Avenue", 120, 6));
        boardAllSpace.set(8, new Property("Rosa Park Avenue", 120, 6));
        boardAllSpace.set(11, new Property("Balmont Park Avenue", 150, 10));
        boardAllSpace.set(13, new Property("Yemans Avenue", 150, 10));
        boardAllSpace.set(16, new Property("Bangladesh Avenue", 170, 12));
    }

    // for adding players to the game
    public void addPlayer(Player player) {
        allPlayers.add(player);
        System.out.println("Player " + player.getPlayerName() + " has joined the game.");
    }
    private void initCards(){
        chanceCards = new ArrayList<>();
        communityChestCards = new ArrayList<>();
        // Example Cards
        chanceCards.add(new Card("Bank pays you dividend", 50, 0));
        chanceCards.add(new Card("Go back 3 spaces", 0, -3));
        communityChestCards.add(new Card("Pay hospital fees", -100, 0));
        communityChestCards.add(new Card("Advance to Go", 200, 0));
    }
    public Card drawChanceCard(){ return chanceCards.get(random.nextInt(chanceCards.size())); }
    public Card drawCommunityChestCard(){ return communityChestCards.get(random.nextInt(communityChestCards.size())); }


    // get the property at a board position
    public Property getSpace(int playerPosition) {
        return boardAllSpace.get(playerPosition % boardSize);
    }

    // get all players
    public List<Player> getAllPlayers() {
        return allPlayers;
    }
}
