package com.example.monopoly;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class MainMenuController {

    @FXML
    private void startNewGame() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("game-board.fxml"));
            Scene scene = new Scene(loader.load(), 600, 400);

            Stage stage = (Stage) newGameButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Monopoly Game");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void loadGame() {
        // For now just print, later implement loading saved game
        System.out.println("Load game clicked! (Not implemented yet)");
    }

    @FXML
    private javafx.scene.control.Button newGameButton;
    @FXML
    private javafx.scene.control.Button loadGameButton;
}
