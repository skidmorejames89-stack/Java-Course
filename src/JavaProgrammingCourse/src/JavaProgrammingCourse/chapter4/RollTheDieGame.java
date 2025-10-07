package JavaProgrammingCourse.chapter4;
/*
 * ROLL THE DIE GAME:
 * The objective of this game is to travel the entire game board of 20 spaces within 5 die rolls
 * Roll the die for the user and advance the user that number of spaces on the board
 * After each roll, tell the user what space they are on and how many spaces they have left
 * Repeat this until 5 rolls have been completed
 * However if the users gets 20 before the 5 rolls, end the game - they win
 * If they are greater than or less than 20 spaces exactly - they lose
 */

import java.util.Random;
import java.util.Scanner;

public class RollTheDieGame {

    public static void main(String args[]){

        int totalSpaces = 20;
        int spacesLeft = 20;
        int totalRolls = 5;
        int currentSpace = 0;

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Die game!");
        System.out.println("You'll have 5 attempts to roll 20 spaces exactly");
        System.out.println("Go over or under 20 and you'll lose!");
        for(int i=1; i<=totalRolls; i++){
            int die = random.nextInt(6) + 1;
            spacesLeft = spacesLeft - die;
            currentSpace = currentSpace + die;
            if(currentSpace == totalSpaces){
                System.out.println("You've rolled a " + die + ". You are on space " + currentSpace + ". Congratulations. You WIN!!");
                break;
            }
            else if(i==totalRolls && currentSpace < totalSpaces){
                System.out.println("You've rolled a " + die + ". You are on space " + currentSpace + ". Sorry but you fell short of the goal");
                break;
            }
            else if(currentSpace > totalSpaces){
                System.out.println("You've rolled a " + die + ". You are on space " + currentSpace + ". Sorry but you over shot the goal");
                break;
            }
            else {
                System.out.println("You've rolled a " + die + ". You are now on space " + currentSpace + " and have " + spacesLeft + " more to go.");
            }
                System.out.println();
        }
    }
}
