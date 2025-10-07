package JavaProgrammingCourse.chapter14;
/*
 * COIN TOSS GAME
 * A field called side
 * Encapsulation
 * Constant variables ofr heads and tails
 * a method called flip which randomly chooses heads or tails and assigns the value to side
 */

import java.util.Random;

public class Coin {

    private static String side;

    public static String getSide() {
        return side;
    }

    public static void setSide(String side) {
        Coin.side = side;
    }
    public static String flip(){
        Random random = new Random();
        int ht;
        ht = random.nextInt(2);
        if (ht == 0){
            setSide("Heads");
        } else {
            setSide("Tails");        }
        System.out.println(side);
        return side;
    }


}
