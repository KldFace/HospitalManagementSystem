package hospital;

import java.util.Locale;

public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        specialization = "Not assigned";
        salary = 0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = Person.isNonBlank(specialization)
                ? specialization.trim() : "Not assigned";
        this.salary = isValidSalary(salary) ? salary : 0;
    }

    public String getSpecialization() {
        return specialization;
    }

    public boolean setSpecialization(String specialization) {
        if (!Person.isNonBlank(specialization)) {
            return false;
        }
        this.specialization = specialization.trim();
        return true;
    }

    public double getSalary() {
        return salary;
    }

    public boolean setSalary(double salary) {
        if (!isValidSalary(salary)) {
            return false;
        }
        this.salary = salary;
        return true;
    }

    private static boolean isValidSalary(double salary) {
        return Double.isFinite(salary) && salary >= 0;
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT,
                "Doctor #%d | Name: %s | Age: %d | Specialization: %s | Salary: %.2f",
                id, getName(), getAge(), specialization, salary);
    }
}
