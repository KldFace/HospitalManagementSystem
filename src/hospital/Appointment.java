package hospital;

public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        if (patient == null || doctor == null) {
            throw new IllegalArgumentException("Patient and doctor are required.");
        }
        // Association: keep references to the existing people.
        this.patient = patient;
        this.doctor = doctor;
        // Composition: create and own the details internally.
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public String getDate() {
        return details.getDate();
    }

    public String getTime() {
        return details.getTime();
    }

    public String getRoom() {
        return details.getRoom();
    }

    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Appointment | " + details
                + "\n  " + patient
                + "\n  " + doctor;
    }
}
