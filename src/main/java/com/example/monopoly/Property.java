package com.example.monopoly;


// Public class for Property
public class Property {
    private String nameProperty;
    private int purchasePrice;
    private int rentPrice;
    private Player owner;
    private int houses;       // number of houses on the property
    private boolean hasHotel; // true if property has a hotel

    // Constructor with name, price, and rent
    public Property(String name, int buyingPrice, int rent) {
        this.nameProperty = name;
        this.purchasePrice = buyingPrice;
        this.rentPrice = rent;
        this.owner = null;
        this.houses = 0;
        this.hasHotel = false;
    }

    // Getter and setters
    public String getNameProperty() {
        return nameProperty;
    }

    public int getPurchasePrice() {
        return purchasePrice;
    }

    public int getRentPrice() {
        return rentPrice;
    }

    public Player getOwner() {
        return owner;
    }

    public void setOwner(Player owner) {
        this.owner = owner;
    }

    public boolean isOwned() {
        return owner != null;
    }

    // Houses & hotel logic
    public int getHouses() {
        return houses;
    }

    public boolean hasHotel() {
        return hasHotel;
    }

    public void buildHouse() {
        if (houses < 4) {
            houses++;
        } else if (houses == 4 && !hasHotel) {
            houses = 0;
            hasHotel = true;
        }
    }

    // Rent price including houses and hotel
    public int getRentPriceWithBuildings() {
        int totalRent = rentPrice;
        totalRent += houses * 5; // Each house adds $5
        if (hasHotel) totalRent += 25; // Hotel adds $25
        return totalRent;
    }
}
