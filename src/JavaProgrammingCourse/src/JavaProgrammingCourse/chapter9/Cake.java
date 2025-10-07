package JavaProgrammingCourse.chapter9;

public class Cake {

    protected String flavour;
    protected double price;

    public Cake(){
        flavour = "Plain";
        price = 1.99;
        System.out.println("I Am A " + flavour + " Cake!");
        System.out.println("I Cost £" + price);
    }
    public Cake(String flavour, double price){
        setFlavour(flavour);
        setPrice(price);
        System.out.println("I Am A " + flavour + " Cake!");
        System.out.println("I Cost £" + price);
    }

    public String getFlavour() {
        return flavour;
    }

    public void setFlavour(String flavour) {
        this.flavour = flavour;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }


}
