package com.example.monopoly;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import java.util.Random;

public class GameBoardController {

    @FXML
    private Label playerTurnLabel;
    @FXML
    private Label playerMoneyLabel;
    @FXML
    private Label playerPositionLabel;
    @FXML
    private Button rollButton;
    @FXML
    private Button buyPropertyButton;
    @FXML
    private Label housesLabel;
    @FXML
    private Label hotelLabel;
    @FXML
    private Button buildHouseButton;

    private Player currentPlayer;
    private Board board;
    private GameManager gameManager;
    private int currentPlayerIndex = 0;
    private Random random = new Random();


    public void initialize() {
        board = new Board();
        gameManager = new GameManager(board);

        // Add example players
        board.addPlayer(new Player("Alice"));
        board.addPlayer(new Player("Bob"));

        updateUI();
    }

    @FXML
    private void buildHouse() {
        Player player = board.getAllPlayers().get(currentPlayerIndex);
        Property property = board.getSpace(player.getThePosition());

        if (property != null && property.getOwner() == player) {
            player.buildHouse(); // uses your original Player.buildHouse() method
        } else {
            System.out.println("You must own the property to build!");
        }

        updateUI();
    }


    @FXML
    private void rollDice() {
        currentPlayer = board.getAllPlayers().get(currentPlayerIndex);
        gameManager.takeTheTurn(currentPlayer);
        updateUI();
    }

    @FXML
    private void buyProperty() {
        currentPlayer = board.getAllPlayers().get(currentPlayerIndex);
        Property property = board.getSpace(currentPlayer.getThePosition());

        if (property != null && !property.isOwned() && currentPlayer.getMoney() >= property.getPurchasePrice()) {
            currentPlayer.subtractMoney(property.getPurchasePrice());
            property.setOwner(currentPlayer);
            currentPlayer.addProperty(property);
            showMessage(currentPlayer.getPlayerName() + " bought " + property.getNameProperty());
        } else if (property != null && property.getOwner() == currentPlayer) {
            // Build houses/hotels
            currentPlayer.buildHouse();
            showMessage(currentPlayer.getPlayerName() + " built a house/hotel on " + property.getNameProperty());
        }

        updateUI();
    }

    private void nextTurn() {
        currentPlayerIndex = (currentPlayerIndex + 1) % board.getAllPlayers().size();
        currentPlayer = board.getAllPlayers().get(currentPlayerIndex);
        updateUI();
    }

    private void updateUI() {
        Player player = board.getAllPlayers().get(currentPlayerIndex);
        Property property = board.getSpace(player.getThePosition());

        playerTurnLabel.setText("Current Player: " + player.getPlayerName());
        playerMoneyLabel.setText("Money: $" + player.getMoney());
        playerPositionLabel.setText("Position: " + player.getThePosition());

        if (property != null && property.getOwner() == player) {
            housesLabel.setText("Houses: " + player.getHouse());
            hotelLabel.setText("Hotel: " + (player.hashotel() ? "Yes" : "No"));
        } else {
            housesLabel.setText("Houses: 0");
            hotelLabel.setText("Hotel: No");
        }
    }


    private void showMessage(String msg) {
        System.out.println(msg);
        playerTurnLabel.setText(msg);
    }
}
