package JavaProgrammingCourse.chapter6;

public class PhoneBillPrint {

    public static void main(String args[]){

        //Itemized Bill
        PhoneBill Bill1 = new PhoneBill(1, 25.60, 300, 400);
        double overage = Bill1.getOverage(300, 400);
        double tax = Bill1.getTax(25.60, overage);
        double total = Bill1.getTotal(25.60, overage, tax);
        Bill1.getItemizedBill(25.60, overage, tax, total);
    }
}
