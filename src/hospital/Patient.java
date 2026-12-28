package hospital;

import java.util.Locale;

public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        diagnosis = "Not assigned";
        outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        this.diagnosis = Person.isNonBlank(diagnosis)
                ? diagnosis.trim() : "Not assigned";
        this.outstandingBalance = Double.isFinite(outstandingBalance)
                && outstandingBalance >= 0 ? outstandingBalance : 0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public boolean setDiagnosis(String diagnosis) {
        if (!Person.isNonBlank(diagnosis)) {
            return false;
        }
        this.diagnosis = diagnosis.trim();
        return true;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    private boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        double newBalance = outstandingBalance + amount;
        if (!Double.isFinite(newBalance)) {
            return false;
        }
        outstandingBalance = newBalance;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidAmount(amount) || amount > outstandingBalance) {
            return false;
        }
        outstandingBalance -= amount;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        // Direct access to protected id; private inherited fields use getters.
        return String.format(Locale.ROOT,
                "Patient #%d | Name: %s | Age: %d | Diagnosis: %s | Balance: %.2f",
                id, getName(), getAge(), diagnosis, outstandingBalance);
    }
}
