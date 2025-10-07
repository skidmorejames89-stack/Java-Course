package JavaProgrammingCourse.chapter10;

public class Apple extends FruitMarket{

    public void removeSeeds(){
        System.out.println("Seeds have been removed");
    }

    @Override
    public void makeJuice(){
        System.out.println("Apple juice has been made");
    }

    public Apple(){
        calories = 100;
    }
}
