package hospital;

public class AppointmentDetails {
    private final String date;
    private final String time;
    private final String room;

    public AppointmentDetails(String date, String time, String room) {
        if (!Person.isNonBlank(date) || !Person.isNonBlank(time) || !Person.isNonBlank(room)) {
            throw new IllegalArgumentException("Date, time and room cannot be blank.");
        }
        this.date = date.trim();
        this.time = time.trim();
        this.room = room.trim();
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return "Date: " + date + " | Time: " + time + " | Room: " + room;
    }
}
