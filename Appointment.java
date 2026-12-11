/**
 * Appointment.java
 * Stores details of a booked appointment between a patient and a doctor.
 * Demonstrates: Encapsulation, association between Patient and Doctor objects.
 *
 * Sample Output:
 * Appointment [ID: A001, Patient: Ravi Kumar, Doctor: Dr. Arjun Rao, Date/Time: 2025-07-10 10:30, Status: Confirmed]
 */
public class Appointment {

    // Private fields (Encapsulation)
    private String appointmentId;
    private String patientName;   // Store name for quick display
    private String doctorName;    // Store name for quick display
    private String patientId;
    private String doctorId;
    private String dateTime;      // Format: "YYYY-MM-DD HH:MM"
    private String status;        // "Confirmed" or "Cancelled"

    // Constructor to create a new appointment
    public Appointment(String appointmentId, String patientId, String patientName,
                       String doctorId, String doctorName, String dateTime) {
        this.appointmentId = appointmentId;
        this.patientId     = patientId;
        this.patientName   = patientName;
        this.doctorId      = doctorId;
        this.doctorName    = doctorName;
        this.dateTime      = dateTime;
        this.status        = "Confirmed"; // Default status on booking
    }

    // Getters
    public String getAppointmentId() { return appointmentId; }
    public String getPatientName()   { return patientName; }
    public String getDoctorName()    { return doctorName; }
    public String getPatientId()     { return patientId; }
    public String getDoctorId()      { return doctorId; }
    public String getDateTime()      { return dateTime; }
    public String getStatus()        { return status; }

    // Cancel this appointment
    public void cancel() {
        this.status = "Cancelled";
    }

    // Display appointment info
    @Override
    public String toString() {
        return String.format(
            "Appointment [ID: %s, Patient: %s, Doctor: %s, Date/Time: %s, Status: %s]",
            appointmentId, patientName, doctorName, dateTime, status);
    }
}
