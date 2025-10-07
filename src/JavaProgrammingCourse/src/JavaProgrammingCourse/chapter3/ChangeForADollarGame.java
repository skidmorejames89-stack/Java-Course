package JavaProgrammingCourse.chapter3;

import java.util.Scanner;

public class ChangeForADollarGame {

    public static void main(String args[]){

        //Currency variables
        int penny = 1;
        int fiveP = 5;
        int tenP = 10;
        int twentyP = 20;
        int onePound = 100;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to 'Change for a pound' " + "Your goal is to enter enough change to make exactly £1");

        //How many pennies?
        System.out.println("How many pennies would you like?");
        int onePCoins = scanner.nextInt();
        int totalOneP = onePCoins * penny;

        //How many 5ps?
        System.out.println("How many 5ps would you like?");
        int fivePCoins = scanner.nextInt();
        int totalFiveP = fivePCoins * fiveP;

        //How many 10ps?
        System.out.println("How many 10ps would you like?");
        int tenPCoins = scanner.nextInt();
        int totalTenP = tenPCoins * tenP;

        //How Many 20ps?
        System.out.println("How many 20ps would you like?");
        int twentyPCoins = scanner.nextInt();
        int totalTwentyP = twentyPCoins * twentyP;

        //Work out if the player has £1
        int totalCoins = totalOneP + totalFiveP + totalTenP + totalTwentyP;

        if(totalCoins == onePound){
            System.out.println("Congratulations! You got exactly £1. You Win!");
        } else if(totalCoins < onePound){
            int totalCoinsLess = onePound - totalCoins;
            System.out.println("Sorry! Looks like you were under by " + totalCoinsLess + "p");
        } else {
            int totalCoinsMore = totalCoins - onePound;
            System.out.println("Sorry! Looks like you were over by " + totalCoinsMore + "p");
        }


    }
}
