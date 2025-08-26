package com.example.game;

import java.util.Scanner;
import java.util.Random;

public class NumberGame {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Random rand = new Random();

            int numberToGuess = rand.nextInt(100) + 1;
            int guess;
            int attempts = 0;
            int maxAttempts = 5;

            System.out.println("Guess the number between 1 and 100. You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                attempts++;

                if (guess == numberToGuess) {
                    System.out.println("Congratulations! You guessed the correct number in " + attempts + " attempts.");
                    break;
                } else if (guess < numberToGuess) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }

                if (attempts == maxAttempts) {
                    System.out.println("Sorry! You've used all attempts. The correct number was: " + numberToGuess);
                }
            }

            sc.close();
        }
    }
