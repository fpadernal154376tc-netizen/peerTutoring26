/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.game_activity;
import java.util.Scanner;
/**
 *
 * @author user
 */
public class Game_Activity {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int secretNumber = 7;
        int guessNumber = 0;
        int choice;
        
        String[] messages = {
            "Keep Trying!",
            "You can do this woah!",
            "Almost there!!",
            "Great! wow!",
        };
        
        System.out.println("==== GUESS THE NUMBER ====");
        System.out.println("Guess a number from 1 to 10");
        
        while (guessNumber != secretNumber) {
            
            System.out.println("\n1. Guess the number");
            System.out.println("2. Exit Game");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            
            if (choice == 2){
                System.out.println("Thank you for playing");
                System.exit(0);
            } else if (choice == 1){
                System.out.print("Enter your guess: ");
                guessNumber = input.nextInt();
                
                checkGuess(guessNumber, secretNumber);

                if (guessNumber != secretNumber){
                    System.out.println("\n==== ENCOURAGEMENT ====");

                    for (int i = 0; i < 4; i++){
                        System.out.println(messages[i]);
                    }
                }
                
            } else { 
                System.out.println("Invalid choice!! Try again");
            }
        }

        if (guessNumber != secretNumber) {}
        
        System.out.println("Congratulations! you got the correct answer, nice!");
        input.close();
    }
    
    public static void checkGuess(int guess, int secretNumber){
        
        if (guess < secretNumber) {
            System.out.println("A bit lower.. maybe add more!");
        } else if (guess > secretNumber){
            System.out.println("A bit higher, reduce the guess!");
        } else {
            System.out.println("Correct! You got the answer!");
        }
    }
}
    