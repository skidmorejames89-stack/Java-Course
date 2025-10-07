package JavaProgrammingCourse.chapter5;

import java.util.Scanner;

/*
 * PHONE BILL CALCULATOR
 * Calculate the final of someone's phone bill
 * Allow the operator to input the plan fee and the number of overage minutes
 * Charge the user 0.25p for every minute they were over their plan and 15% tax on the subtotal
 * Create separate methods to calculate the tax, overage fees and final total
 * Print the itemized bill
 */
public class PhoneBillCalculator {
    static Scanner scanner = new Scanner(System.in);
    static double overageCharge = 0.25;

    public static void main(String args[]){

        //Plan fee cost
        System.out.println("How much does this plan cost in $:");
        double planFee = scanner.nextDouble();

        //Number of overage minutes
        System.out.println("Enter the overage in minutes:");
        int minutes = scanner.nextInt();
        scanner.close();

        //Call methods for Tax, Overage Fess and Total
        double overageFees = getOverageFee(minutes);
        double subTotalTax = getSubTotalTax(planFee, overageFees);

        //Statement costs Plan, Overage, Tax and Total
        getTotalBill(planFee, overageFees, subTotalTax);

    }

    private static void  getTotalBill(double planFee, double overageFees, double subTotalTax){
        double totalBill = planFee + overageFees + subTotalTax;
        System.out.println("Phone Bill Statement:");
        System.out.println("Plan: $" + String.format("%.2f", planFee));
        System.out.println("Overage: $" + String.format("%.2f", overageFees));
        System.out.println("Tax: $" + String.format("%.2f", subTotalTax));
        System.out.println("Total: $" + String.format("%.2f", totalBill));
    }

    private static double getSubTotalTax(double planFee, double overageFees) {
        double rate = 0.15;
        double subTotalTax = (planFee + overageFees) * rate;
        return subTotalTax;
    }

    private static double getOverageFee(int minutes) {
        double overageFees = minutes * overageCharge;
        return overageFees;
    }

}
