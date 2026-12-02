import java.io.Serializable;

public class Appointment implements Serializable {
    private String id;
    private String patientName;
    private String doctorName;
    private String date;

    public Appointment(String id, String patientName, String doctorName, String date) {
        this.id = id;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.date = date;
    }

    public String getId() { return id; }

    @Override
    public String toString() {
        return id + " | " + patientName + " | " + doctorName + " | " + date;
    }
}
