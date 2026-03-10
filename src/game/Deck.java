package game;
import game.Card;
import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ak3ra
 */
public class Deck {
private ArrayList<Card> deck = new ArrayList<Card>();

    // Constructor: build all 52 cards
    public Deck() {
        // suits: 0-3, values: 0-12
        for (int suit = 0; suit < 4; suit++) {
            for (int value = 0; value < 13; value++) {
                deck.add(new Card(suit, value));
            }
        }
    }

    public void printAllCards() {
        for (Card c : deck) {
            System.out.println(c);
        }
    }

    public int countCards() {
        return deck.size();
    }

}
