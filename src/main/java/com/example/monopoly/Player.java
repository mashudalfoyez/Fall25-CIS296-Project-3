package com.example.monopoly;

import java.util.ArrayList;
import java.util.List;

// Class for Player
public class Player {
    private String playerName;
    private int money;
    private int thePosition;
    private boolean isInJail;
    private List<Property> properties;

    // Constructor with default money and position
    public Player(String name) {
        this.playerName = name;
        this.money = 1500;
        this.thePosition = 0;
        this.isInJail = false;
        this.properties = new ArrayList<>();
    }

    // Getter and setters
    public String getPlayerName() {
        return playerName;
    }

    public int getMoney() {
        return money;
    }

    public int getThePosition() {
        return thePosition;
    }

    public boolean isInJail() {
        return isInJail;
    }

    public void addMoney(int totalAmount) {
        money += totalAmount;
    }

    public void subtractMoney(int totalAmount) {
        money -= totalAmount;
    }

    public void setThePosition(int newPosition) {
        this.thePosition = newPosition;
    }

    public void setInsideJail() {
        isInJail = true;
        thePosition = 10;
        subtractMoney(55); // jail fee
    }

    public void comeOutFromJail() {
        isInJail = false;
    }

    public boolean moves(int theSteps) {
        thePosition = (thePosition + theSteps) % 40;
        return false;
    }

    public boolean ifItBankrupt() {
        return money <= 0;
    }

    // Properties
    public void addProperty(Property property) {
        properties.add(property);
    }

    public void cleanProperties() {
        properties.clear();
    }

    public List<Property> getProperties() {
        return properties;
    }

    // Move player by roll (used by GameManager)
    public void move(int roll) {
        thePosition = (thePosition + roll) % 40;
    }

    // Building logic for properties
    public void buildHouse(Property property) {
        if (properties.contains(property)) {
            property.buildHouse();
        }
    }

    public int getRentWithBuildings(Property property) {
        if (properties.contains(property)) {
            return property.getRentPriceWithBuildings();
        }
        return property.getRentPrice();
    }

    public void buildHouse() {
    }

    public String getHouse() {
        return null;
    }

    public boolean hashotel() {
        return false;
    }
}
