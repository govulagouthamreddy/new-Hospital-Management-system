/**
 * Doctor.java
 * Represents a doctor in the hospital management system.
 * Demonstrates: Encapsulation, and serves as a base for polymorphism.
 *
 * Sample Output:
 * Doctor [ID: D001, Name: Dr. Arjun Rao, Specialization: Cardiology, Available: true]
 */
public class Doctor {

    // Private fields (Encapsulation)
    private String doctorId;
    private String name;
    private String specialization;
    private boolean available; // true = available for appointments

    // Constructor
    public Doctor(String doctorId, String name, String specialization, boolean available) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.available = available;
    }

    // Getters
    public String getDoctorId()        { return doctorId; }
    public String getName()            { return name; }
    public String getSpecialization()  { return specialization; }
    public boolean isAvailable()       { return available; }

    // Setters
    public void setAvailable(boolean available)       { this.available = available; }
    public void setSpecialization(String spec)        { this.specialization = spec; }
    public void setName(String name)                  { this.name = name; }

    // Display doctor info
    @Override
    public String toString() {
        return String.format("Doctor [ID: %s, Name: %s, Specialization: %s, Available: %s]",
                doctorId, name, specialization, available ? "Yes" : "No");
    }
}
