package JavaProgrammingCourse.chapter8;
/*
 * PASSWORD VALIDATOR
 * Validate the complexity of a proposed password by assuring it meets these rules
 * at least 8 characters long
 * contain an uppercase letter
 * contain a special character
 * not contain the username
 * not the same as the old password
 */

import java.util.Scanner;

public class PasswordValidator {

    private static final int minCharacters = 8;
    private static String username = "JamesSkidmore";
    private static String oldPassword = "JimmyTheDog!";
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){
        System.out.println("Please enter a new password:");
        String newPassword = scanner.next();

        while(checkMinCharacters(newPassword)==false ||
            checkUpperCase(newPassword)==false ||
            checkUsername(newPassword)==false ||
            checkOldPassword(newPassword)==false){
            System.out.println("Please enter a new password:");
            newPassword = scanner.next();
        }
        scanner.close();

        System.out.println("Congratulations you have successfully changed your password");

    }

    public static boolean checkMinCharacters(String password){
        if(password.length()<minCharacters){
            System.out.println("Your password needs to be at least 8 characters long.");
            return false;
        }
        return true;
    }

    public static boolean checkUpperCase(String password){
        boolean upperCase = false;
        for(int i=0; i<password.length(); i++){
            if(Character.isUpperCase(password.charAt(i))){
                upperCase = true;
            }
        }
        if(upperCase==false){
            System.out.println("You need to have at least 1 uppercase letter.");
        }
        return upperCase;
    }

    public static boolean checkUsername(String password){
        if(password.equalsIgnoreCase(username)){
            System.out.println("Sorry your password cannot match your Username.");
            return false;
        }
        return true;
    }

    public static boolean checkOldPassword(String password){
        if(password.equalsIgnoreCase(oldPassword)){
            System.out.println("Sorry your new password can't be the same as your old password.");
            return false;
        }
        return true;
    }


}
