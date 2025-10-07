package JavaProgrammingCourse.chapter12;

import java.util.*;

public class CollectionDemo {

    public static void main(String[] args){
        //setDemo();
        //listDemo();
        //queueDemo();
        mapDemo();

    }

    public static void setDemo(){
        Set<String> fruit = new HashSet<>();
        fruit.add("Apple");
        fruit.add("Lemon");
        fruit.add("Banana");
        fruit.add("Orange");
        fruit.add("Lemon");

        System.out.println(fruit.size());
        System.out.println(fruit);

        var i = fruit.iterator();
        while(i.hasNext()){
            System.out.println(i.next());
        }

        for(String item: fruit){
            System.out.println(item);
        }

        fruit.forEach(System.out::print);
    }

    public static void listDemo(){
        List fruit = new ArrayList();
        fruit.add("Apple");
        fruit.add("Lemon");
        fruit.add("Banana");
        fruit.add("Orange");
        fruit.add("Lemon");

        System.out.println(fruit.get(2));
        System.out.println(fruit.size());
        System.out.println(fruit);
    }

    public static void queueDemo(){
        Queue fruit = new LinkedList();
        fruit.add("Apple");
        fruit.add("Lemon");
        fruit.add("Banana");
        fruit.add("Orange");
        fruit.add("Lemon");

        System.out.println(fruit.size());
        System.out.println(fruit);
    }

    public static void mapDemo(){
        Map<String, Integer> fruitCalories = new HashMap();
        fruitCalories.put("Apple", 95);
        fruitCalories.put("Lemon", 20);
        fruitCalories.put("Banana", 105);
        fruitCalories.put("Orange", 45);
        fruitCalories.put("Lemon", 17);

        System.out.println(fruitCalories.size());
        System.out.println(fruitCalories);

        for(var entry:fruitCalories.entrySet()){
            System.out.println(entry.getValue());
        }

        fruitCalories.forEach((k,v) -> System.out.println("Fruit: " + k + ", Calories: " + v));
    }
}
