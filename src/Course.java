import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class Course {
    private final String name;
    private final Map<Student, List<Grade>> grades;
    public Course(String name) {
        this.name = name;
        grades = new HashMap<>();
    }
    public void addStudent(Student student, List<Grade> grades) {
        this.grades.put(student, grades);
    }
    public void removeStudent(Student student) {
        grades.remove(student);
    }
    public void removeFailingGrades(Student student) {
        Iterator<Grade> it = grades.get(student).iterator();
        while (it.hasNext()) {
            Grade grade = it.next();
            if(grade.getGrade() < 50) it.remove();
        }
    }
    public double getAverage(Student student) {
        double sum = 0;
        for(Grade grade : grades.get(student)) {
            sum += grade.getGrade();
        }
        return sum / grades.get(student).size();
    }
    public void addGrades(Student student, List<Grade> grades) {
        this.grades.get(student).addAll(grades);
    }
    public void displayCourseInfo() {
        System.out.println("Name: " + name);
        for (Student student : grades.keySet()) {
            System.out.println("------ STUDENT ------");
            System.out.println("Student: " + student.toString());
            System.out.print("Grades: ");
            for (Grade grade : grades.get(student)) {
                System.out.print(grade.getGrade() + "/100  ");
            }
            System.out.printf("\nAverage: %.2f/100\n", getAverage(student));
            System.out.println("------ STUDENT ------");
        }
    }
}
