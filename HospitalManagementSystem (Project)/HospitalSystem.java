import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class HospitalSystem extends JFrame implements Manageable {
    private ArrayList<Patient> patients;
    private ArrayList<Doctor> doctors;
    private ArrayList<Appointment> appointments;

    private JTextArea output;

    public HospitalSystem() {
        patients = DataStore.load("patients.dat");
        doctors = DataStore.load("doctors.dat");
        appointments = DataStore.load("appointments.dat");

        setTitle("Hospital Management System");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        output = new JTextArea();
        output.setEditable(false);
        add(new JScrollPane(output), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new GridLayout(2, 4, 8, 8));

        addButton(buttons, "Add Patient", () -> addPatient());
        addButton(buttons, "View Patients", () -> viewPatients());
        addButton(buttons, "Search Patient", () -> searchPatient());
        addButton(buttons, "Delete Patient", () -> deletePatient());

        addButton(buttons, "Add Doctor", () -> addDoctor());
        addButton(buttons, "View Doctors", () -> viewDoctors());
        addButton(buttons, "Book Appointment", () -> addAppointment());
        addButton(buttons, "View Appointments", () -> viewAppointments());

        add(buttons, BorderLayout.NORTH);
    }

    private void addButton(JPanel panel, String text, Runnable action) {
        JButton button = new JButton(text);
        button.addActionListener(e -> action.run());
        panel.add(button);
    }

    private String ask(String message) {
        return JOptionPane.showInputDialog(this, message);
    }

    private void addPatient() {
        try {
            String id = ask("Patient ID:");
            String name = ask("Patient Name:");
            int age = Integer.parseInt(ask("Age:"));
            String phone = ask("Phone:");
            String disease = ask("Disease:");

            if (id == null || name == null || phone == null || disease == null ||
                id.trim().isEmpty() || name.trim().isEmpty()) {
                throw new Exception("Please enter all details.");
            }

            for (Patient p : patients) {
                if (p.getId().equalsIgnoreCase(id)) {
                    throw new Exception("Patient ID already exists.");
                }
            }

            patients.add(new Patient(id, name, age, phone, disease));
            DataStore.save("patients.dat", patients);
            output.setText("Patient added successfully.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Age must be a number.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void viewPatients() {
        output.setText("PATIENT RECORDS\n\n");
        for (Patient p : patients) output.append(p.toString() + "\n");
    }

    private void searchPatient() {
        String id = ask("Enter Patient ID:");
        for (Patient p : patients) {
            if (p.getId().equalsIgnoreCase(id)) {
                output.setText(p.toString());
                return;
            }
        }
        output.setText("Patient not found.");
    }

    private void deletePatient() {
        String id = ask("Enter Patient ID to delete:");
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getId().equalsIgnoreCase(id)) {
                patients.remove(i);
                DataStore.save("patients.dat", patients);
                output.setText("Patient deleted.");
                return;
            }
        }
        output.setText("Patient not found.");
    }

    private void addDoctor() {
        try {
            String id = ask("Doctor ID:");
            String name = ask("Doctor Name:");
            int age = Integer.parseInt(ask("Age:"));
            String phone = ask("Phone:");
            String specialization = ask("Specialization:");

            if (id == null || name == null || phone == null || specialization == null ||
                id.trim().isEmpty() || name.trim().isEmpty()) {
                throw new Exception("Please enter all details.");
            }

            for (Doctor d : doctors) {
                if (d.getId().equalsIgnoreCase(id)) {
                    throw new Exception("Doctor ID already exists.");
                }
            }

            doctors.add(new Doctor(id, name, age, phone, specialization));
            DataStore.save("doctors.dat", doctors);
            output.setText("Doctor added successfully.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Age must be a number.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void viewDoctors() {
        output.setText("DOCTOR RECORDS\n\n");
        for (Doctor d : doctors) output.append(d.toString() + "\n");
    }

    private void addAppointment() {
        try {
            String id = ask("Appointment ID:");
            String patient = ask("Patient Name:");
            String doctor = ask("Doctor Name:");
            String date = ask("Date and Time:");

            if (id == null || patient == null || doctor == null || date == null ||
                id.trim().isEmpty() || patient.trim().isEmpty() ||
                doctor.trim().isEmpty() || date.trim().isEmpty()) {
                throw new Exception("Please enter all appointment details.");
            }

            appointments.add(new Appointment(id, patient, doctor, date));
            DataStore.save("appointments.dat", appointments);
            output.setText("Appointment booked.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void viewAppointments() {
        output.setText("APPOINTMENTS\n\n");
        for (Appointment a : appointments) output.append(a.toString() + "\n");
    }

    @Override
    public void showRecords() {
        viewPatients();
    }
}
