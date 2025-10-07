package JavaProgrammingCourse.chapter2;

import java.util.Scanner;

public class MadLibs {

    public static void main(String arg[]){
        System.out.println("Welcome to Mad Libs");
        System.out.println("Could you please give me a Season?");
        Scanner scanner = new Scanner(System.in);
        String season = scanner.next();
        System.out.println("Could you please give me a whole number?");
        int number = scanner.nextInt();
        System.out.println("Could you please give me an adjective?");
        String adjective = scanner.next();
        scanner.close();
        System.out.println("On a " + adjective + " " + season + " day, I drink a minimum of " + number + " Cups of coffee.");




    }
}
