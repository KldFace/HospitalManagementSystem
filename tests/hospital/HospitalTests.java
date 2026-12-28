package hospital;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

public class HospitalTests {
    private static int passed = 0;

    public static void main(String[] args) {
        // Run the menu first, so sample IDs are 1 through 6.
        testConsole();

        Person person = new Person();
        Patient p = new Patient("Test Patient", 30, "Check-up", 5000);
        Doctor d = new Doctor("Test Doctor", 40, "General Practice", 400000);
        Patient defaultPatient = new Patient();
        Doctor defaultDoctor = new Doctor();

        Set<Integer> ids = new HashSet<>();
        for (Person item : new Person[]{person, p, d, defaultPatient, defaultDoctor}) {
            ids.add(item.getId());
        }
        check("Unique IDs across both subclasses and constructors", ids.size() == 5
                && d.getId() == p.getId() + 1);

        Doctor invalid = new Doctor("  ", -1, null, Double.NaN);
        Patient invalidPatient = new Patient(null, 121, " ", -20);
        check("Invalid constructor values use safe defaults",
                invalid.getName().equals("Unknown") && invalid.getAge() == 0
                        && invalid.getSpecialization().equals("Not assigned")
                        && invalid.getSalary() == 0
                        && invalidPatient.getName().equals("Unknown")
                        && invalidPatient.getAge() == 0
                        && invalidPatient.getDiagnosis().equals("Not assigned")
                        && invalidPatient.getOutstandingBalance() == 0);
        check("No-argument constructors use defaults",
                defaultPatient.getName().equals("Unknown") && defaultPatient.getAge() == 0
                        && defaultPatient.getDiagnosis().equals("Not assigned")
                        && defaultPatient.getOutstandingBalance() == 0
                        && defaultDoctor.getName().equals("Unknown") && defaultDoctor.getAge() == 0
                        && defaultDoctor.getSpecialization().equals("Not assigned")
                        && defaultDoctor.getSalary() == 0);
        check("Invalid setters preserve existing values", !d.setName(null)
                && !d.setAge(121) && !d.setSalary(-10) && !d.setSalary(Double.POSITIVE_INFINITY)
                && !d.setSpecialization("  ") && !p.setDiagnosis(null)
                && d.getName().equals("Test Doctor") && d.getAge() == 40
                && d.getSalary() == 400000 && d.getSpecialization().equals("General Practice")
                && p.getDiagnosis().equals("Check-up"));
        check("Valid setters accept age boundaries and zero salary",
                d.setAge(0) && d.getAge() == 0 && d.setAge(120) && d.getAge() == 120
                        && d.setSalary(0) && d.getSalary() == 0
                        && d.setName("Updated Doctor") && d.getName().equals("Updated Doctor")
                        && p.setDiagnosis("Updated diagnosis"));

        Billable billable = p;
        check("Charge 2000 to 5000 -> 7000",
                billable.addCharge(2000) && p.getOutstandingBalance() == 7000);
        check("Pay 3000 from 7000 -> 4000",
                billable.payBill(3000) && p.getOutstandingBalance() == 4000);
        check("Reject payment of 5000 from 4000", !billable.payBill(5000)
                && p.getOutstandingBalance() == 4000);
        boolean rejected = true;
        for (double amount : new double[]{0, -100, Double.NaN,
                Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY}) {
            rejected &= !billable.addCharge(amount) && !billable.payBill(amount)
                    && p.getOutstandingBalance() == 4000;
        }
        check("Reject zero, negative and nonfinite amounts", rejected);
        Patient huge = new Patient("Large balance", 20, "Check-up", Double.MAX_VALUE);
        check("Reject overflow without changing balance",
                !huge.addCharge(Double.MAX_VALUE) && huge.getOutstandingBalance() == Double.MAX_VALUE);
        check("Full payment is permitted", p.payBill(4000) && p.getOutstandingBalance() == 0);

        Doctor[] doctorArray = {d};
        Department department = new Department("Primary Care", doctorArray);
        Appointment appointment = new Appointment(p, d, "2027-01-12", "09:00", "101");
        doctorArray[0] = defaultDoctor;
        Doctor[] returned = department.getDoctors();
        returned[0] = defaultDoctor;
        check("Aggregation protects the array and retains original doctor",
                department.getDoctors()[0] == d && department.toString().contains("Updated Doctor"));
        check("Association retains existing patient and doctor",
                appointment.getPatient() == p && appointment.getDoctor() == d);
        check("Composition stores date, time and room",
                appointment.getDate().equals("2027-01-12")
                        && appointment.getTime().equals("09:00")
                        && appointment.getRoom().equals("101")
                        && appointment.toString().contains("Room: 101"));
        check("Separate appointments own separate details",
                new Appointment(p, d, "2027-01-13", "10:00", "102").getRoom().equals("102")
                        && appointment.getRoom().equals("101"));
        check("Doctor update is visible through an existing appointment and department",
                d.setSpecialization("Cardiology")
                        && appointment.toString().contains("Specialization: Cardiology")
                        && department.toString().contains("Specialization: Cardiology"));

        boolean blankRejected = false;
        try {
            new Appointment(p, d, " ", "09:00", "101");
        } catch (IllegalArgumentException e) {
            blankRejected = true;
        }
        check("Blank appointment details are rejected", blankRejected);

        Person[] people = {p, d};
        check("Object.toString is overridden through Person references",
                people[0].toString().contains("Patient #") && people[0].toString().contains("Diagnosis:")
                        && people[1].toString().contains("Doctor #") && people[1].toString().contains("Salary:"));
        System.out.println("\nAll " + passed + " tests passed.");
    }

    private static void testConsole() {
        String input = String.join("\n",
                "1", "2", "3", "4", "5", "1", "5", "4",
                "6", "1", "2000", "7", "1", "3000", "7", "1", "5000",
                "6", "1", "0", "6", "1", "-50", "6", "1", "NaN", "7", "1", "Infinity",
                "6", "1", "abc", "6", "4", "8", "1", "8", "4", "",
                "8", "4", "Cardiology", "4", "5", "999", "abc", "99", "0") + "\n";
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
            Main.main(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
        String output = buffer.toString(StandardCharsets.UTF_8);
        check("Menu and polymorphism display all sample objects",
                output.contains("Patient #1") && output.contains("Patient #2")
                        && output.contains("Patient #3") && output.contains("Doctor #4")
                        && output.contains("Doctor #5") && output.contains("Doctor #6")
                        && output.contains("=== Patients ===") && output.contains("=== Doctors ==="));
        check("Menu displays departments and appointments with linked objects",
                output.contains("Department: Primary Care") && output.contains("Department: Neurology")
                        && output.contains("Appointment | Date: 2027-01-12")
                        && output.contains("Room: 101") && output.contains("Room: 202")
                        && output.contains("Room: 103"));
        check("Menu processes charge and payment",
                output.contains("Charge added successfully.") && output.contains("Current balance: 7000.00")
                        && output.contains("Payment completed successfully.") && output.contains("Current balance: 4000.00"));
        check("Menu rejects excessive and invalid payments/charges",
                countOccurrences(output, "Error: amount rejected. Balance unchanged.") == 5
                        && output.contains("Error: enter a number"));
        check("Menu rejects wrong object type and blank specialization",
                output.contains("Error: the selected person is not a patient.")
                        && output.contains("Error: the selected person is not a doctor.")
                        && output.contains("Error: specialization cannot be blank."));
        check("Menu updates doctor; appointment shows new specialization",
                output.contains("Specialization updated successfully.")
                        && output.substring(output.indexOf("Specialization updated successfully."))
                        .contains("Specialization: Cardiology"));
        check("Menu handles unknown ID and invalid input without crashing",
                output.contains("Error: person not found.") && output.contains("Error: enter a whole number.")
                        && output.contains("Error: unknown menu option."));
        check("Menu exits normally", output.trim().endsWith("Goodbye!"));
    }

    private static int countOccurrences(String text, String value) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(value, index)) >= 0) {
            count++;
            index += value.length();
        }
        return count;
    }

    private static void check(String description, boolean condition) {
        if (!condition) {
            throw new AssertionError("FAIL: " + description);
        }
        passed++;
        System.out.println("PASS: " + description);
    }
}
