
class Employee {
    public double calculateSalary() {
        return 0; 
    }
}

class Manager extends Employee {
    private double baseSalary;
    private double bonus;

    public Manager(double baseSalary, double bonus) {
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + bonus;
    }
}

class Programmer extends Employee {
    private double baseSalary;
    private int extraHours;
    private double hourlyRate;

    public Programmer(double baseSalary, int extraHours, double hourlyRate) {
        this.baseSalary = baseSalary;
        this.extraHours = extraHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + (extraHours * hourlyRate);
    }
}

public class Main {
    public static void main(String[] args) {
        Manager manager = new Manager(5000, 1500);
        Programmer programmer = new Programmer(4000, 10, 50);

        System.out.println("Manager Salary: " + manager.calculateSalary());
        System.out.println("Programmer Salary: " + programmer.calculateSalary());
    }
}