import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Grades {

    public static void main(String[] args) {
        
        Map<String, Double> studentGrades = new HashMap<>();

        studentGrades.put("Ozzy Osbourne", 2.5);
        studentGrades.put("Oliver Sykes", 3.8);
        studentGrades.put("Chester Bennington", 4.0);
        studentGrades.put("Ronnie Randke", 4.0); 
        studentGrades.put("James Hetfield", 3.5);
        studentGrades.put("Corey Taylor", 3.2);

        System.out.println("All Students and GPAs: " + studentGrades);
        System.out.println("--------------------------------------------------");

        double maxGpa = -1.0;
        List<String> topStudents = new ArrayList<>();

        for (Map.Entry<String, Double> entry : studentGrades.entrySet()) {
            double currentGpa = entry.getValue();
            String studentName = entry.getKey();

            if (currentGpa > maxGpa) {
                maxGpa = currentGpa;
                topStudents.clear(); 
                topStudents.add(studentName);
            } else if (currentGpa == maxGpa) {
                topStudents.add(studentName); 
            }
        }
        
        System.out.println("Highest GPA: " + maxGpa);
        System.out.println("Student with highest GPA: " + topStudents);
        System.out.println("--------------------------------------------------");

        double totalGpa = 0.0;
        for (Double gpa : studentGrades.values()) {
            totalGpa += gpa;
        }
        
        double averageGpa = totalGpa / studentGrades.size();
        System.out.printf("Average GPA: %.2f\n", averageGpa);
        System.out.println("--------------------------------------------------");

        int belowAverageCount = 0;
        for (Double gpa : studentGrades.values()) {
            if (gpa < averageGpa) {
                belowAverageCount++;
            }
        }
        
        System.out.println("GPA lower than the average: " + belowAverageCount);
    }
}