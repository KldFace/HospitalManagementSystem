package hospital;

public class Department {
    private final String name;
    private final Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        if (!Person.isNonBlank(name) || doctors == null) {
            throw new IllegalArgumentException("Department name and doctor array are required.");
        }
        this.name = name.trim();
        this.doctors = doctors.clone();
        for (Doctor doctor : this.doctors) {
            if (doctor == null) {
                throw new IllegalArgumentException("Doctor cannot be null.");
            }
        }
    }

    public String getName() {
        return name;
    }

    public Doctor[] getDoctors() {
        // Copy the array structure, not the independent Doctor objects.
        return doctors.clone();
    }

    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("Department: " + name);
        for (Doctor doctor : doctors) {
            result.append("\n  ").append(doctor);
        }
        return result.toString();
    }
}
