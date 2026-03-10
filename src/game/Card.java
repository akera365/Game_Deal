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
   
    private int suit, value;

    private String[] cardSuit = {"Spades", "Diamonds", "Hearts", "Clubs"};
    private String[] cardValue = {"Ace", "2", "3", "4", "5",
                                  "6", "7", "8", "9", "10",
                                  "Jack", "Queen", "King"};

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

    // Optional (helps with display)
    public String getSuitName() {
        return cardSuit[suit];
    }

    public String getValueName() {
        return cardValue[value];
    }

    @Override
    public String toString() {
        String cardInfo = cardValue[value] + " of " + cardSuit[suit];
        return cardInfo;
    }

}
