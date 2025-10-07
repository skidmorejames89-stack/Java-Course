package JavaProgrammingCourse.chapter6;

public class PhoneBill {

    private int phoneId;
    private double baseCost;
    private int allottedMinutes;
    private int minutesUsed;
    private double overageCharge = 0.25;
    private double rate = 0.15;

    public PhoneBill(){
    }

    public PhoneBill(int phoneId){
        this.phoneId = phoneId;
    }

    public PhoneBill (int phoneId, double baseCost, int allottedMinutes, int minutesUsed){
        this.phoneId = phoneId;
        this.baseCost = baseCost;
        this.allottedMinutes = allottedMinutes;
        this.minutesUsed = minutesUsed;
    }

    public double getOverage(int allottedMinutes, int minutesUsed){
        if(minutesUsed > allottedMinutes){
            return (minutesUsed - allottedMinutes) * overageCharge;
        } else {
            return 0;
        }
    }

    public double getTax(double baseCost, double overage){
        return (baseCost + overage) * rate;
    }

    public double getTotal(double baseCost, double overage, double tax){
        return baseCost + overage + tax;
    }

    public void getItemizedBill(double baseCost, double overage, double tax, double total){
        System.out.println("Phone Bill Statement:");
        System.out.println("Plan: $" + String.format("%.2f", baseCost));
        System.out.println("Overage: $" + String.format("%.2f", overage));
        System.out.println("Tax: $" + String.format("%.2f", tax));
        System.out.println("Total: $" + String.format("%.2f", total));
    }


}
