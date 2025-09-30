abstract class Employee {
    protected String name;
    protected double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public abstract double calculateBonus();

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {
    public Manager(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        return salary * 0.20;
    }
}

class Developer extends Employee {
    public Developer(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        return salary * 0.10;
    }
}

public class EmployeeTest {
    public static void main(String[] args) {
        Employee manager = new Manager("Alice", 50000);
        Employee developer = new Developer("Bob", 40000);

        manager.displayDetails();
        System.out.println("Bonus: " + manager.calculateBonus());

        System.out.println();

        developer.displayDetails();
        System.out.println("Bonus: " + developer.calculateBonus());
    }
}
