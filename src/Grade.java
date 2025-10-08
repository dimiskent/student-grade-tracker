public class Grade {
    public Grade(double grade) {
        setGrade(grade);
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        if(grade <= 100 && grade >= 0)
            this.grade = grade;
        else System.out.println("Must be between 0 & 100, operation aborted!");
    }

    private double grade;
}
