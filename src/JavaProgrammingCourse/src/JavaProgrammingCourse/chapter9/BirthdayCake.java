package JavaProgrammingCourse.chapter9;

public class BirthdayCake extends Cake{

    protected int candles = 16;

    public int getCandles() {
        return candles;
    }

    public void setCandles(int candles) {
        this.candles = candles;
    }

    public BirthdayCake(){
        super("Birthday", 4.99);
        System.out.println("I have " + candles + " Candles.");
    }

}
