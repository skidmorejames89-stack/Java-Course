package JavaProgrammingCourse.chapter7;
/*
 * DAY OF THE WEEK
 * Make an array that holds the textual values of the days of the week
 * Have the user input a number corresponding to the day of the week
 * Assume the week starts on Monday
 * Your program should output the String that represents the day of the week
 */

import java.util.Scanner;

public class DayOfTheWeek {
    private static String[] weekdays = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){
        System.out.println("Welcome to Day of the Week!");
        System.out.println("Tell me what day you'd like, pick between 1 and 7");
        int day = scanner.nextInt();
        scanner.close();
        System.out.println("The Day is: " + getDay(day, weekdays));
    }

    public static String getDay(int day, String weekdays[]){
        return weekdays[day -1];
    }


}
