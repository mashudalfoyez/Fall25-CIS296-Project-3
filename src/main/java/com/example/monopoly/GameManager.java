package com.example.monopoly;

import java.util.Random;

// Class for game logics and controls the flows
public class GameManager {
    private Random random;
    private Board ranBoard;
    private StringBuilder actionLog; // store messages for GUI

    // Constructor
    public GameManager(Board ranBoard) {
        this.ranBoard = ranBoard;
        this.random = new Random();
        this.actionLog = new StringBuilder();
    }
// it will help to handeld the pplayer card
public void handleCard(Player player){
    int pos = player.getThePosition();
    Card card = null;
    if (pos == 2 || pos == 17 || pos == 33) card = ranBoard.drawChanceCard();
    else if (pos == 7 || pos == 22 || pos == 36) card = ranBoard.drawCommunityChestCard();

    if (card != null) {
        player.addMoney(card.getMoneyEffect());
        player.moves(card.getMoveEffect());
        System.out.println(player.getPlayerName() + " drew a card: " + card.getDescription());
    }
}

    // Return latest turn log for GUI
    public String getLastActionLog() {
        return actionLog.toString();
    }

    // Clear log
    private void clearLog() {
        actionLog.setLength(0);
    }

    // Roll two dice six-sided
    public int[] rollTheDice() {
        int dice1 = random.nextInt(6) + 1;
        int dice2 = random.nextInt(6) + 1;
        return new int[]{dice1, dice2};
    }

    // checks the both dice got same value
    public boolean isIsDoubles(int[] dice) {
        return dice[0] == dice[1];
    }

    // handled the player turn
    public void takeTheTurn(Player player) {
        clearLog();

        if (player.getMoney() <= 0) {
            actionLog.append(player.getPlayerName()).append(" is bankrupt and can't go.\n");
            releaseProperties(player);
            ranBoard.getAllPlayers().remove(player);
            return;
        }

        int doublesCounts = 0;
        while (doublesCounts < 3) {
            int[] dice = rollTheDice();
            int totalSteps = dice[0] + dice[1];

            actionLog.append(player.getPlayerName())
                    .append(" rolled ")
                    .append(dice[0])
                    .append(" and ")
                    .append(dice[1])
                    .append(".\n");

            if (isIsDoubles(dice)) {
                doublesCounts++;
                actionLog.append("Double! ").append(player.getPlayerName())
                        .append(" gets another roll.\n");

                if (doublesCounts == 3) {
                    actionLog.append(player.getPlayerName())
                            .append(" rolled 3 doubles. Going to jail.\n");
                    player.setThePosition(10);
                    player.subtractMoney(50); // Jail fee
                    player.setInsideJail();
                    return;
                }
            } else {
                doublesCounts = 0;
            }

            moveThePlayer(player, totalSteps);

            if (!isIsDoubles(dice)) {
                break;
            }
        }
    }

    // using the method to move player forward and handle
    private void moveThePlayer(Player player, int totalSteps) {
        int theOldPos = player.getThePosition();
        int theNewPos = (theOldPos + totalSteps) % 40;

        if (theNewPos < theOldPos) {
            player.addMoney(200);
            actionLog.append(player.getPlayerName())
                    .append(" passed GO and received $200.\n");
        }

        player.setThePosition(theNewPos);
        Property theLandProperty = ranBoard.getSpace(theNewPos);

        if (theLandProperty == null) {
            actionLog.append(player.getPlayerName())
                    .append(" landed on a non-property space.\n");
            return;
        }

        // property is unowned → buy option
        if (!theLandProperty.isOwned()) {
            if (player.getMoney() >= theLandProperty.getPurchasePrice()) {
                player.subtractMoney(theLandProperty.getPurchasePrice());
                theLandProperty.setOwner(player);
                actionLog.append(player.getPlayerName())
                        .append(" bought ")
                        .append(theLandProperty.getNameProperty())
                        .append(" for $")
                        .append(theLandProperty.getPurchasePrice())
                        .append(".\n");
            } else {
                actionLog.append(player.getPlayerName())
                        .append(" can't afford ")
                        .append(theLandProperty.getNameProperty())
                        .append(".\n");
            }
        } else if (theLandProperty.getOwner() != player) {
            int rentValue = theLandProperty.getRentPrice();
            player.subtractMoney(rentValue);
            theLandProperty.getOwner().addMoney(rentValue);

            actionLog.append(player.getPlayerName())
                    .append(" paid $")
                    .append(rentValue)
                    .append(" rent to ")
                    .append(theLandProperty.getOwner().getPlayerName())
                    .append(".\n");

            if (player.ifItBankrupt()) {
                actionLog.append(player.getPlayerName())
                        .append(" went bankrupt!\n");
                releaseProperties(player);
                ranBoard.getAllPlayers().remove(player);
            }
        } else {
            actionLog.append(player.getPlayerName())
                    .append(" landed on their own property.\n");
        }
    }

    // using this method to free all of bankrupt
    private void releaseProperties(Player player) {
        for (Property property : player.getProperties()) {
            property.setOwner(null);
        }
        player.cleanProperties();
    }
}
