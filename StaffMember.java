/**
 * StaffMember.java
 * Abstract base class for all hospital staff (doctors, receptionists, etc.)
 * Demonstrates:
 *  - Inheritance: subclasses extend this class
 *  - Polymorphism: subclasses override displayRole()
 *  - Encapsulation: private fields with getters
 *
 * Note: This replaces an optional file (like Login.java or Bill.java)
 * to properly demonstrate OOP inheritance in the project.
 */
public abstract class StaffMember {

    // Private fields shared by all staff
    private String staffId;
    private String name;

    // Constructor
    public StaffMember(String staffId, String name) {
        this.staffId = staffId;
        this.name    = name;
    }

    // Getters
    public String getStaffId() { return staffId; }
    public String getName()    { return name; }

    /**
     * Abstract method — every staff subclass must define their own role.
     * Demonstrates polymorphism: same method, different behavior per class.
     *
     * Example:
     *   Receptionist -> "Receptionist"
     *   Doctor       -> "Doctor"
     */
    public abstract String displayRole();

    // Common display format for any staff
    @Override
    public String toString() {
        return String.format("Staff [ID: %s, Name: %s, Role: %s]",
                staffId, name, displayRole());
    }
}
