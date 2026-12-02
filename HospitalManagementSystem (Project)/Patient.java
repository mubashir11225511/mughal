// Patient inherits Person
public class Patient extends Person {
    private String disease;

    public Patient(String id, String name, int age, String phone, String disease) {
        super(id, name, age, phone);
        this.disease = disease;
    }

    public String getDisease() { return disease; }

    @Override
    public String showInfo() {
        return "Patient: " + getName() + ", Disease: " + disease;
    }

    @Override
    public String toString() {
        return getId() + " | " + getName() + " | " + getAge() + " | " + getPhone() + " | " + disease;
    }
}
