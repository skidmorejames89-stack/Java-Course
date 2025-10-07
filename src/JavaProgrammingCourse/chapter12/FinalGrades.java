package JavaProgrammingCourse.chapter12;

import java.util.Map;

public class FinalGrades {

    public static void main(String[] args){

        Map <String, Integer> oldGrades = TestResults.getOriginalGrades();
        Map <String, Integer> newGrades = TestResults.getMakeUpGrades();

        for (var student:newGrades.entrySet()){
            Integer firstScore = oldGrades.get(student.getKey());
            Integer secondScore = newGrades.get(student.getKey());

            if(secondScore>firstScore){
                oldGrades.put(student.getKey(),secondScore);
            }

            System.out.println("Student: " + student.getKey() + ", Grade: " + oldGrades.get(student.getKey()) );
        }



    }
}
