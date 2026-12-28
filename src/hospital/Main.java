package hospital;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient p1 = new Patient("Amina Sadykova", 27, "Seasonal allergy", 5000);
        Patient p2 = new Patient("Daniyar Bekov", 35, "Migraine", 3000);
        Patient p3 = new Patient();
        p3.setName("Sara Karimova");
        p3.setAge(42);
        p3.setDiagnosis("Routine check-up");
        p3.addCharge(1500);

        Doctor d1 = new Doctor("Alikhan Omarov", 40, "General Practice", 480000);
        Doctor d2 = new Doctor("Aigerim Nurlanova", 38, "Neurology", 520000);
        Doctor d3 = new Doctor();
        d3.setName("Timur Saparov");
        d3.setAge(45);
        d3.setSpecialization("Internal Medicine");
        d3.setSalary(500000);

        Patient[] patients = {p1, p2, p3};
        Doctor[] doctors = {d1, d2, d3};
        Department[] departments = {
                new Department("Primary Care", new Doctor[]{d1, d3}),
                new Department("Neurology", new Doctor[]{d2})
        };
        Appointment[] appointments = {
                new Appointment(p1, d1, "2027-01-12", "09:00", "101"),
                new Appointment(p2, d2, "2027-01-12", "10:30", "202"),
                new Appointment(p3, d3, "2027-01-13", "14:00", "103")
        };

        // Polymorphism: each displayInfo() is selected by the actual object type.
        Person[] people = {p1, p2, p3, d1, d2, d3};
        System.out.println("=== Polymorphism demonstration ===");
        displayPeople(people);

        // An Appointment sees the change because it references the same Doctor.
        System.out.println("\n=== Shared reference demonstration: before ===");
        appointments[0].displayInfo();
        d1.setSpecialization("Family Medicine");
        System.out.println("=== Shared reference demonstration: after ===");
        appointments[0].displayInfo();

        Scanner scanner = new Scanner(System.in);
        while (true) {
            printMenu();
            System.out.print("Select option: ");
            // End-of-input also allows normal termination.
            if (!scanner.hasNextLine()) {
                System.out.println("Goodbye!");
                break;
            }
            Integer choice = readInt(scanner, "");
            if (choice == null) {
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("=== Patients ===");
                    displayPeople(patients);
                    break;
                case 2:
                    System.out.println("=== Doctors ===");
                    displayPeople(doctors);
                    break;
                case 3:
                    for (Department department : departments) {
                        department.displayInfo();
                    }
                    break;
                case 4:
                    for (Appointment appointment : appointments) {
                        appointment.displayInfo();
                    }
                    break;
                case 5:
                    Person person = readPerson(scanner, people);
                    if (person != null) {
                        person.displayInfo();
                    }
                    break;
                case 6:
                    processBill(scanner, people, true);
                    break;
                case 7:
                    processBill(scanner, people, false);
                    break;
                case 8:
                    updateSpecialization(scanner, people);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Error: unknown menu option.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== Hospital Management System ===");
        System.out.println("1. Display all patients");
        System.out.println("2. Display all doctors");
        System.out.println("3. Display departments and their doctors");
        System.out.println("4. Display appointments and details");
        System.out.println("5. Find a person by ID");
        System.out.println("6. Add a patient charge");
        System.out.println("7. Pay a patient bill");
        System.out.println("8. Update a doctor's specialization");
        System.out.println("0. Exit");
    }

    private static void displayPeople(Person[] people) {
        for (Person person : people) {
            person.displayInfo();
        }
    }

    private static Person findById(Person[] people, int id) {
        for (Person person : people) {
            if (person.getId() == id) {
                return person;
            }
        }
        return null;
    }

    private static Person readPerson(Scanner scanner, Person[] people) {
        Integer id = readInt(scanner, "Enter person ID: ");
        if (id == null) {
            return null;
        }
        Person person = findById(people, id);
        if (person == null) {
            System.out.println("Error: person not found.");
        }
        return person;
    }

    private static void processBill(Scanner scanner, Person[] people, boolean charge) {
        Person person = readPerson(scanner, people);
        if (person == null) {
            return;
        }
        if (!(person instanceof Patient)) {
            System.out.println("Error: the selected person is not a patient.");
            return;
        }

        Patient patient = (Patient) person;
        Double amount = readDouble(scanner, "Enter amount: ");
        if (amount == null) {
            return;
        }
        Billable billable = patient;
        boolean success = charge ? billable.addCharge(amount) : billable.payBill(amount);
        if (success) {
            System.out.println(charge ? "Charge added successfully." : "Payment completed successfully.");
        } else {
            System.out.println("Error: amount rejected. Balance unchanged.");
        }
        System.out.printf(Locale.ROOT, "Current balance: %.2f%n", patient.getOutstandingBalance());
    }

    private static void updateSpecialization(Scanner scanner, Person[] people) {
        Person person = readPerson(scanner, people);
        if (person == null) {
            return;
        }
        if (!(person instanceof Doctor)) {
            System.out.println("Error: the selected person is not a doctor.");
            return;
        }

        System.out.print("Enter new specialization: ");
        if (!scanner.hasNextLine()) {
            return;
        }
        Doctor doctor = (Doctor) person;
        if (doctor.setSpecialization(scanner.nextLine())) {
            System.out.println("Specialization updated successfully.");
        } else {
            System.out.println("Error: specialization cannot be blank.");
        }
    }

    private static Integer readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (scanner.hasNextLine()) {
            try (Scanner line = new Scanner(scanner.nextLine())) {
                if (line.hasNextInt()) {
                    int value = line.nextInt();
                    if (!line.hasNext()) {
                        return value;
                    }
                }
            }
            System.out.println("Error: enter a whole number.");
        }
        return null;
    }

    private static Double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (scanner.hasNextLine()) {
            try (Scanner line = new Scanner(scanner.nextLine())) {
                line.useLocale(Locale.ROOT);
                if (line.hasNextDouble()) {
                    double value = line.nextDouble();
                    if (!line.hasNext()) {
                        return value;
                    }
                }
            }
            System.out.println("Error: enter a number (use a decimal point).");
        }
        return null;
    }
}
