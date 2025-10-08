import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Course math = new Course("Math");
        Student s1 = new Student("Joe", 14);
        Student s2 = new Student("Jane", 15);
        Student s3 = new Student("", 1); // John Doe, 12

        List<Grade> s1Grades = new ArrayList<>();
        List<Grade> s2Grades = new ArrayList<>();
        List<Grade> s3Grades = new ArrayList<>();
        s1Grades.add(new Grade(74));
        s1Grades.add(new Grade(74));
        s1Grades.add(new Grade(74));

        s2Grades.add(new Grade(50));
        s2Grades.add(new Grade(20));
        s2Grades.add(new Grade(60));

        s3Grades.add(new Grade(20));
        s3Grades.add(new Grade(20));
        s3Grades.add(new Grade(90));

        math.addStudent(s1, s1Grades);
        math.addStudent(s2, s2Grades);
        math.addStudent(s3, s3Grades);

        System.out.println("Before removing failing grades");
        System.out.println(math.getAverage(s2));
        math.removeFailingGrades(s2);
        System.out.println("After removing failing grades & adding Student 3 grades onto Student 1");
        System.out.println(math.getAverage(s2));

        math.displayCourseInfo();
        System.out.println("REMOVING STUDENT 3, ADDING ITS GRADES ONTO STUDENT 1");
        math.removeStudent(s3);
        math.addGrades(s1, s3Grades);
        math.displayCourseInfo();
    }
}
