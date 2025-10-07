package JavaProgrammingCourse.chapter10;

public class Market {

    public static void main(String[] args){

        FruitMarket pear = new Apple();
        pear.makeJuice();
        ((Apple) pear).removeSeeds();
        System.out.println("This pear has " + pear.calories + " calories");

        pear = new Banana();
        pear.makeJuice();
        ((Banana) pear).peel();
        System.out.println("This pear has " + pear.calories + " calories");
    }
}
