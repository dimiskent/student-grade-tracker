public class Student {
    private final String name;
    private final int age;
    public Student(String name, int age) {
        this.name = name.isEmpty() ? "John Doe" : name;
        this.age = Math.max(age, 12);
    }
    public String toString() {
        return name + " (" + age + ")";
    }
}
