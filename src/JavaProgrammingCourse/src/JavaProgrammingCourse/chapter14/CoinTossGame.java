package JavaProgrammingCourse.chapter14;
/*
 * COIN TOSS GAME
 * Create two players
 * ask player 1 to choose heads or tails
 * ensure player 1's guess is valid
 * automatically assign player 2's guess to the opposite of what player 1 chose
 * flip the coin
 * determine winner based on what the coin landed on
 * use methods appropriately
 */

import java.util.Scanner;

public class CoinTossGame {

    static Scanner scanner = new Scanner(System.in);
    static String playerOneGuess;
    static String playerTwoGuess;
    static String coinToss;

    public static void main(String args[]){

        System.out.println("Welcome to the coin toss game");
        System.out.println("First Player");
        Player player1 = new Player(getPlayerName());
        System.out.println("Second Player");

        Player player2 = new Player(getPlayerName());
        System.out.println(player1.getPlayerName());
        playerOneGuess = getPlayerOneGuess();
        System.out.println("You have chosen:" + playerOneGuess);
        playerTwoGuess = getPlayerTwoGuess(playerOneGuess);
        System.out.println(player2.getPlayerName() + " you will be " + playerTwoGuess);
        coinToss = Coin.flip();
        checkCoin(coinToss, playerOneGuess, player1.getPlayerName(), player2.getPlayerName());

    }

    public static String getPlayerName(){
        String name;
        System.out.println("What is your name?");
        name = scanner.next();
        return name;
    }

    public static String getPlayerOneGuess(){
        String guess;
        System.out.println("Please choose Heads or Tails");
        guess = scanner.next();
        return guess;
    }

    public static String getPlayerTwoGuess(String playerOneGuess){
        String guess;
        if(playerOneGuess.equalsIgnoreCase("Heads")){
            guess = "Tails";
        } else {
            guess = "Heads";
        }
        return guess;
    }

    public static void checkCoin(String side, String playerOneGuess, String playerOneName,String playerTwoName){
        if(side.equalsIgnoreCase(playerOneGuess)){
            System.out.println("Congratulations " + playerOneName + " Wins!");
        } else {
            System.out.println("Congratulations " + playerTwoName + " Wins!");
        }
    }

}
