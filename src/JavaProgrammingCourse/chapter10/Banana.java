package JavaProgrammingCourse.chapter10;

public class Banana extends FruitMarket{

    public void peel(){
        System.out.println("Banana skin has been peeled");
    }

    @Override
    public void makeJuice() {
        System.out.println("Banana juice has been made");
    }

    public Banana(){
        calories = 200;
    }
}
