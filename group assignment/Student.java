public class Student {

    /*
    (a) Encapsulation is an OOP principle that combines
    data and methods into one class while restricting
    direct access to the data.

    Benefits:
    1. Protects data from unauthorized modification.
    2. Allows data validation through getters and setters.
    */

    private String name;
    private int age;
    private double grade;

    // (b) Constructor
    public Student(String name, int age, double grade) {
        setName(name);
        setAge(age);
        setGrade(grade);
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid name");
        }
        this.name = name;
    }

    // Getter for age
    public int getAge() {
        return age;
    }

    // Setter for age
    public void setAge(int age) {
        if (age < 5 || age > 100) {
            throw new IllegalArgumentException("Invalid age");
        }
        this.age = age;
    }

    // Getter for grade
    public double getGrade() {
        return grade;
    }

    // Setter for grade
    public void setGrade(double grade) {
        if (grade < 0 || grade > 20) {
            throw new IllegalArgumentException("Invalid grade");
        }
        this.grade = grade;
    }

    // (c) Check whether the student is passing
    public boolean isPassing() {
        return grade >= 10;
    }

    /*
    (d) Removing the setter for name makes the class safer
    because the student's name cannot be changed after
    the object has been created.
    */

    // Main method to test the program
    public static void main(String[] args) {

        Student student = new Student("Maduk", 22, 15);

        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Grade: " + student.getGrade());
        System.out.println("Passing: " + student.isPassing());

        // Example of changing the grade
        student.setGrade(18);

        System.out.println("New grade: " + student.getGrade());
    }
}
