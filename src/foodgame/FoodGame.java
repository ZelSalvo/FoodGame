package foodgame;

import java.util.Scanner;
import java.util.Random;

public class FoodGame {
    public static void main(String[] args) {
        Scanner scanner =  new Scanner(System.in);
        Random random = new Random();
        
        String[] foodWords = {"ADOBO", "SINIGANG", "SISIG", "LECHON", "HALOHALO", "PANCIT", "KAREKARE", "LUMPIA", "BIBINGKA", "BALUT"};
        String[] foodSentences = {
            "A savory staple braised in soy sauce, vinegar, garlic, and bay leaves.",
            "A sour, comforting soup usually cooked with tamarind broth, mest or seafood, and vegetables.",
            "A sizzling dish of finely chopped pork seasoned with calamansi, onions, and chili.",
            "A festive whole roasted pig famous for its crispy golden-brown skin.",
            "A colorful shaved-ice dessert layered with sweet beans, nata de coco, ube, and milk.",
            "A noodle dish commonly served at Filipino gatherings as a symbol of long life.",
            "A thick peanut-based stew paired with oxtail or tripe and served with bagoong.",
            "Crispy fried or fresh spring rolls filled with vegetables or savory meat.",
            "A traditional rice cake baked in banana leaves and often topped with salted egg and cheese.",
            "A boiled fertilized duck egg eaten warm with a pinch of salt or vinegar.",
        };
        
        String playerName = "";
        int totalScore = 0;
        int roundsPlayed = 0;
        boolean playAgain = true;
        
        while (true) {
            System.out.print("Enter your player name: ");
            playerName = scanner.nextLine().trim();
            
            if (playerName.isEmpty()) {
                System.out.println("Name cannot be blank, Try again");
            } else {
                break;
            }
        }
        
        System.out.println("WeLCOME TO VAULT BREAKER: PINOY FOOD EDITION, " + playerName.toUpperCase());
        
        while (playAgain) {
            System.out.println("Choose a level:");
            System.out.println("1. Tambay sa kanto (8 attempts)");
            System.out.println("2. Barkada (6 attempts)");
            System.out.println("3. Malupit (5 attempts)");
            System.out.print("Selection: ");
            String levelChoice = scanner.nextLine().trim();
            
            
            int maxAttempts;
            
            switch (levelChoice) {
                case "1" -> maxAttempts = 8;
                case "2" -> maxAttempts = 6;
                case "3" -> maxAttempts = 5;
                default -> {
                    System.out.println("Invalid Choice. Defaulting to Tambay sa kanto (8 attempts.");
                    maxAttempts = 8;
                }
            }
            
            int foodIndex = random.nextInt(foodWords.length);
            String targetFood = foodWords[foodIndex];
            String clueSentence = foodSentences[foodIndex];
            char[] revealed = new char[targetFood.length()];
            
            for (int i = 0; i < revealed.length; i++) {
                revealed[i] = '_';
            }
            
            int attemptsLeft = maxAttempts;
            boolean foodSolved = false;
            
            System.out.println("Category: PINOY FOOD (" + (roundsPlayed + 1) + " of " + foodWords.length + ")");
            System.out.println("Clue: " + clueSentence);
            
            while (attemptsLeft > 0) {
                System.out.print("Food Word: ");
                for (int i = 0; i < revealed.length; i++){
                    System.out.print(revealed[i] + " ");
                }
                System.out.println(" | Attempts Left: " + attemptsLeft);
                
                System.out.print("Guess a single letter: ");
                String guessInput = scanner.nextLine().trim().toUpperCase();
                
                if (guessInput.length() != 1) {
                    System.out.println("Please enter exactly one letter!");
                    continue;
                }
                
                char guessedChar = guessInput.charAt(0);
                boolean hitFound = false;
                
                for (int i = 0; i < targetFood.length(); i++){
                    if (targetFood.charAt(i) == guessedChar && revealed[i] == '_') {
                        revealed[i] = guessedChar;
                        hitFound = true;
                    }
                }
                
                if (hitFound) {
                    totalScore = totalScore + 15;
                    System.out.println("Sheeesh, Sarap!, Correct Letter! +15 points (Score: " + attemptsLeft);
                }
                
                boolean allRevealed = true;
                for (int i = 0; i < revealed.length; i++){
                    if (revealed[i] == '_'){
                        allRevealed = false;
                        break;
                    }
                }
                
                if (allRevealed) {
                    foodSolved = true;
                    int roundBonus = attemptsLeft * 20;
                    totalScore += roundBonus;
                    System.out.println("FOOD UNLOCKED: " + targetFood + "! (Bonus: +" + roundBonus + ")");
                    break;
                }
            }
            
            if (!foodSolved){
                System.out.println("Out of attempts! The food was: " + targetFood);
            }
            
            roundsPlayed++;
            System.out.println("Current Total Score: " + totalScore);
            
            if (roundsPlayed >= foodWords.length){
                System.out.println("You've gone through all 10 pinoy foods!, Next round will loop back ton the start");
            }
            
            while (true) {
            
            System.out.println("Play another pinoy food round? (yes/no): ");
            String againInput = scanner.nextLine().trim();
            
            if (againInput.equalsIgnoreCase("yes")){
                playAgain = true;
                break;
            } else if (againInput.equalsIgnoreCase("no")) {
                playAgain = false;
                break;
            } else {
                System.out.println("Invalid Input., Please type yes or no");
                
            }
        }
        }
        
        System.out.println("===FINAL PINOY FOOD SUMMARY===");
        System.out.println("Player: " + playerName);
        System.out.println("Foods attempted: " + roundsPlayed);
        System.out.println("FInal Score: " + totalScore);
        System.out.println("Eyy Thank you for playing, sheesh");
    }
}