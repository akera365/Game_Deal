package game;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ak3ra
 */
public class Card {

    private int suit;
    private int value;

    public Card(int cSuit, int cValue) {
        suit = cSuit;
        value = cValue;
    }

    public int getSuit() {
        return suit;
    }

    public int getValue() {
        return value;
    }

    public String getSuitName() {
        switch (suit) {
            case 1:
                return "Diamond";
            case 2:
                return "Club";
            case 3:
                return "Heart";
            case 4:
                return "Spade";
            default:
                return "";
        }
    }

    public String getValueName() {
        switch (value) {
            case 1:
                return "A";
            case 11:
                return "J";
            case 12:
                return "Q";
            case 13:
                return "K";
            default:
                return String.valueOf(value);
        }
    }

    public String getImage() {
        return "/images/" + getValueName() + getSuitName() + ".png";
    }

    @Override
    public String toString() {
        return getValueName() + " of " + getSuitName();
    }
}
