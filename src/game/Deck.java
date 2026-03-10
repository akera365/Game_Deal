package game;
import game.Card;
import java.util.ArrayList;
import java.util.Collections;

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
private ArrayList<Card> deckOfCards;
private int currentCard;

   // Constructor: build 52 cards
    public Deck() {

        deckOfCards = new ArrayList<Card>();
        currentCard = 0;

        // 4 suits, 13 values
        for (int suit = 1; suit <= 4; suit++) {
            for (int value = 1; value <= 13; value++) {

                deckOfCards.add(new Card(suit, value));

            }
        }
    }

    // Shuffle the deck
    public void shuffle() {
        Collections.shuffle(deckOfCards);
        currentCard = 0;
    }

    // Deal one card
    public Card dealCard() {

        if (currentCard < deckOfCards.size()) {
            return deckOfCards.get(currentCard++);
        }

        return null;
    }

    // Optional helper
    public int countCards() {
        return deckOfCards.size();
    }

}
