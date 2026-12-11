import java.util.ArrayList;

/**
 * Receptionist.java
 * Represents a hospital receptionist who interacts with the Hospital system.
 * Demonstrates:
 *  - Inheritance: Receptionist IS-A staff member (extends StaffMember)
 *  - Polymorphism: overrides displayRole()
 *  - Encapsulation: private fields with getters
 *  - Delegation: all operations delegate to Hospital object
 *
 * Sample Output:
 * Receptionist Priya logged in. Ready to manage appointments.
 */
public class Receptionist extends StaffMember {

    // Reference to the hospital this receptionist works at
    private Hospital hospital;

    // Constructor
    public Receptionist(String staffId, String name, Hospital hospital) {
        super(staffId, name); // call parent constructor
        this.hospital = hospital;
    }

    // ─── Polymorphism: override parent method ──────────────────────────────

    @Override
    public String displayRole() {
        return "Receptionist";
    }

    // ─── Doctor Operations ─────────────────────────────────────────────────

    /** View all registered doctors */
    public void viewAllDoctors() {
        ArrayList<Doctor> doctors = hospital.getAllDoctors();
        if (doctors.isEmpty()) {
            System.out.println("No doctors registered.");
            return;
        }
        System.out.println("\n--- All Doctors ---");
        for (Doctor d : doctors) {
            System.out.println(d);
        }
    }

    /** Search doctors by specialization keyword */
    public void searchDoctorBySpec(String specialization) {
        ArrayList<Doctor> result = hospital.searchBySpecialization(specialization);
        if (result.isEmpty()) {
            System.out.println("No doctors found for specialization: " + specialization);
            return;
        }
        System.out.println("\n--- Doctors with Specialization: " + specialization + " ---");
        for (Doctor d : result) {
            System.out.println(d);
        }
    }

    /** View only available doctors (open for booking) */
    public void viewAvailableSlots() {
        ArrayList<Doctor> available = hospital.getAvailableDoctors();
        if (available.isEmpty()) {
            System.out.println("No doctors are currently available.");
            return;
        }
        System.out.println("\n--- Available Doctors (Open for Appointments) ---");
        for (Doctor d : available) {
            System.out.println(d);
        }
    }

    // ─── Appointment Operations ─────────────────────────────────────────────

    /**
     * Book an appointment on behalf of the patient.
     * Catches and displays InvalidAppointmentException if booking fails.
     */
    public void bookAppointment(String patientId, String doctorId, String dateTime) {
        try {
            Appointment appt = hospital.bookAppointment(patientId, doctorId, dateTime);
            System.out.println("\nAppointment booked successfully!");
            System.out.println(appt);
        } catch (InvalidAppointmentException e) {
            System.out.println("\n[Error] Cannot book appointment: " + e.getMessage());
        }
    }

    /**
     * Cancel an existing appointment by ID.
     * Catches and displays InvalidAppointmentException if cancellation fails.
     */
    public void cancelAppointment(String appointmentId) {
        try {
            hospital.cancelAppointment(appointmentId);
        } catch (InvalidAppointmentException e) {
            System.out.println("\n[Error] Cannot cancel appointment: " + e.getMessage());
        }
    }

    /** View all appointments (confirmed + cancelled) */
    public void viewAllAppointments() {
        ArrayList<Appointment> appts = hospital.getAllAppointments();
        if (appts.isEmpty()) {
            System.out.println("No appointments booked yet.");
            return;
        }
        System.out.println("\n--- All Appointments ---");
        for (Appointment a : appts) {
            System.out.println(a);
        }
    }
}
