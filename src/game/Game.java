/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package game;

/**
 *
 * @author ak3ra
 */
public class Game {

    public static void main(String[] args) {

        Deck myDeck = new Deck();

        myDeck.printAllCards();

        System.out.println("Number of cards in the deck: " + myDeck.countCards());
    }
}
    

