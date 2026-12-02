// Doctor inherits Person
public class Doctor extends Person {
    private String specialization;

    public Doctor(String id, String name, int age, String phone, String specialization) {
        super(id, name, age, phone);
        this.specialization = specialization;
    }

    public String getSpecialization() { return specialization; }

    @Override
    public String showInfo() {
        return "Doctor: " + getName() + ", Specialization: " + specialization;
    }

    @Override
    public String toString() {
        return getId() + " | " + getName() + " | " + getAge() + " | " + getPhone() + " | " + specialization;
    }
}
