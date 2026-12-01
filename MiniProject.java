//PROJECT 1
//A school wants a program that automatically processes student examination result and deterines their grades. 
//Initial Data
//The position of each student's name corresponds to their score at the same position in the scores array. 
//Use conditional statements in main to determine each student's grade.
//Use a loop to iterate through both arrays.
//Use a condition to identify students who pass (40 and above).
//Use string concatenation to generate the result report. 
// Output it properly formatted. 


import java.util.ArrayList;
public class MiniProject {
    public static void main(String[] args) {

        ArrayList <String> students = new ArrayList<>();
        students.add("John");
        students.add("Mary");
        students.add("David");
        students.add("Sarah");
        students.add("Peter");

        ArrayList <Integer> scores = new ArrayList<>();
        scores.add(85);
        scores.add(32);
        scores.add(74);
        scores.add(68);
        scores.add(45);

        ArrayList<String> grades = new ArrayList<>();
        ArrayList<String> statuses = new ArrayList<>();

        for(int i = 0; i < scores.size(); i++){
            int score = scores.get(i);

            if(score >= 70){
                grades.add("A");
            } else if(score >= 60){
                grades.add("B");
            } else if(score >= 50){
                grades.add("C");
            } else if(score >= 45){
                grades.add("D");
            } else if(score >= 40){
                grades.add("E");
            } else{
                grades.add("Fail");
            }

            if(score >= 40){
                statuses.add("PASS");
            }else{
                 statuses.add("FAIL");
            }
        }

        String result = "\t \t \t ===== STUDENT RESULT REPORT =====";
        for(int i = 0; i < students.size(); i++){
            result += "\n Student: " + students.get(i) + "\n Score: " + scores.get(i) + "\n Grade: " + grades.get(i) + "\n Status: " + statuses.get(i) + "\n\n";
        }
        
        System.out.println(result);
    }
}
