/*
(a) A static field belongs to the class and is shared
by all objects of that class.

An instance field belongs to an individual object,
and each object has its own copy.

(b) The super keyword refers to the immediate parent class.

In a constructor, super() calls the parent constructor.

In a method, super.methodName() calls a method from
the parent class.
*/

// (c) Employee parent class
public class Employee {

    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double monthlyPay() {
        return baseSalary;
    }

    public void describe() {
        System.out.println(name + ": " + monthlyPay());
    }

    // Main method to test all employee classes
    public static void main(String[] args) {

        Employee employee = new Employee("John", 5000);

        Manager manager = new Manager("James", 8000, 2000);

        Intern intern = new Intern("Peter", 4000);

        employee.describe();
        manager.describe();
        intern.describe();
    }
}

// (d) Manager subclass
class Manager extends Employee {

    double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double monthlyPay() {
        return super.monthlyPay() + bonus;
    }
}

// (e) Intern subclass
class Intern extends Employee {

    public Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double monthlyPay() {
        return baseSalary / 2;
    }
}

/*
@Override indicates that a method is overriding a
method from the parent class.

It helps the compiler detect errors in overriding.
*/