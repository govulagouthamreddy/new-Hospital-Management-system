/**
 * Patient.java
 * Represents a patient in the hospital management system.
 * Demonstrates: Encapsulation (private fields + getters/setters)
 *
 * Sample Output:
 * Patient [ID: P001, Name: Ravi Kumar, Age: 30, Gender: Male, Phone: 9876543210]
 */
public class Patient {

    // Private fields (Encapsulation)
    private String patientId;
    private String name;
    private int age;
    private String gender;
    private String phoneNumber;

    // Constructor to initialize patient details
    public Patient(String patientId, String name, int age, String gender, String phoneNumber) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
    }

    // Getters
    public String getPatientId()   { return patientId; }
    public String getName()        { return name; }
    public int getAge()            { return age; }
    public String getGender()      { return gender; }
    public String getPhoneNumber() { return phoneNumber; }

    // Setters
    public void setName(String name)               { this.name = name; }
    public void setAge(int age)                    { this.age = age; }
    public void setGender(String gender)           { this.gender = gender; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    // Display patient info
    @Override
    public String toString() {
        return String.format("Patient [ID: %s, Name: %s, Age: %d, Gender: %s, Phone: %s]",
                patientId, name, age, gender, phoneNumber);
    }
}
