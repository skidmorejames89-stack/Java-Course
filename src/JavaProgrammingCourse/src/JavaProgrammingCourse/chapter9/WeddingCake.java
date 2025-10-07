package JavaProgrammingCourse.chapter9;

public class WeddingCake extends Cake{

    protected int tiers = 4;

    public int getTiers() {
        return tiers;
    }

    public void setTiers(int tiers) {
        this.tiers = tiers;
    }

    public WeddingCake(){
        super("Wedding", 99.99);
        System.out.println("I Have " + tiers + " Tiers");
    }



}
