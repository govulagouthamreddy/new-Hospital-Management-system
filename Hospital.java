import java.util.ArrayList;

/**
 * Hospital.java
 * Core data manager of the system. Stores and manages all patients,
 * doctors, and appointments using ArrayLists.
 *
 * Demonstrates:
 *  - ArrayList usage for dynamic record management
 *  - Encapsulation (data stored privately)
 *  - Exception handling (throws InvalidAppointmentException)
 *
 * Pre-loaded with 3 sample doctors on initialization.
 */
public class Hospital {

    private String hospitalName;

    // Central data stores using ArrayList
    private ArrayList<Patient>     patients     = new ArrayList<>();
    private ArrayList<Doctor>      doctors      = new ArrayList<>();
    private ArrayList<Appointment> appointments = new ArrayList<>();

    // Auto-increment counters for IDs
    private int patientCounter     = 1;
    private int appointmentCounter = 1;

    // Constructor: loads sample doctors automatically
    public Hospital(String hospitalName) {
        this.hospitalName = hospitalName;
        loadSampleDoctors();
    }

    // ─── Pre-loaded Sample Data ─────────────────────────────────────────────

    /**
     * Adds 3 default doctors when system starts.
     * Output:
     *   D001 - Dr. Arjun Rao       - Cardiology   - Available
     *   D002 - Dr. Meena Sharma    - Neurology     - Available
     *   D003 - Dr. Suresh Patil    - Orthopedics   - Not Available
     */
    private void loadSampleDoctors() {
        doctors.add(new Doctor("D001", "Dr. Arjun Rao",    "Cardiology",   true));
        doctors.add(new Doctor("D002", "Dr. Meena Sharma", "Neurology",    true));
        doctors.add(new Doctor("D003", "Dr. Suresh Patil", "Orthopedics",  false));
        System.out.println("[System] 3 sample doctors pre-loaded.");
    }

    // ─── Patient Operations ─────────────────────────────────────────────────

    /** Register a new patient and return generated patient ID */
    public String registerPatient(String name, int age, String gender, String phone) {
        String pid = String.format("P%03d", patientCounter++);
        patients.add(new Patient(pid, name, age, gender, phone));
        return pid;
    }

    /** Find a patient by ID; returns null if not found */
    public Patient findPatientById(String id) {
        for (Patient p : patients) {
            if (p.getPatientId().equalsIgnoreCase(id)) return p;
        }
        return null;
    }

    /** Return all registered patients */
    public ArrayList<Patient> getAllPatients() { return patients; }

    // ─── Doctor Operations ──────────────────────────────────────────────────

    /** Add a new doctor manually */
    public void addDoctor(String id, String name, String spec, boolean available) {
        doctors.add(new Doctor(id, name, spec, available));
    }

    /** Find a doctor by ID; returns null if not found */
    public Doctor findDoctorById(String id) {
        for (Doctor d : doctors) {
            if (d.getDoctorId().equalsIgnoreCase(id)) return d;
        }
        return null;
    }

    /** Search doctors by specialization (case-insensitive partial match) */
    public ArrayList<Doctor> searchBySpecialization(String spec) {
        ArrayList<Doctor> result = new ArrayList<>();
        for (Doctor d : doctors) {
            if (d.getSpecialization().toLowerCase().contains(spec.toLowerCase())) {
                result.add(d);
            }
        }
        return result;
    }

    /** Return all doctors */
    public ArrayList<Doctor> getAllDoctors() { return doctors; }

    /** Return only available doctors */
    public ArrayList<Doctor> getAvailableDoctors() {
        ArrayList<Doctor> available = new ArrayList<>();
        for (Doctor d : doctors) {
            if (d.isAvailable()) available.add(d);
        }
        return available;
    }

    // ─── Appointment Operations ─────────────────────────────────────────────

    /**
     * Book an appointment.
     * Throws InvalidAppointmentException if:
     *   - Patient ID not found
     *   - Doctor ID not found
     *   - Doctor is not available
     */
    public Appointment bookAppointment(String patientId, String doctorId, String dateTime)
            throws InvalidAppointmentException {

        Patient patient = findPatientById(patientId);
        if (patient == null) {
            throw new InvalidAppointmentException("Patient with ID " + patientId + " not found.");
        }

        Doctor doctor = findDoctorById(doctorId);
        if (doctor == null) {
            throw new InvalidAppointmentException("Doctor with ID " + doctorId + " not found.");
        }

        if (!doctor.isAvailable()) {
            throw new InvalidAppointmentException(
                "Doctor " + doctor.getName() + " is not available for appointments.");
        }

        String aid = String.format("A%03d", appointmentCounter++);
        Appointment appt = new Appointment(
            aid, patientId, patient.getName(), doctorId, doctor.getName(), dateTime);
        appointments.add(appt);
        return appt;
    }

    /**
     * Cancel an appointment by appointment ID.
     * Throws InvalidAppointmentException if appointment not found.
     */
    public void cancelAppointment(String appointmentId) throws InvalidAppointmentException {
        for (Appointment a : appointments) {
            if (a.getAppointmentId().equalsIgnoreCase(appointmentId)) {
                if (a.getStatus().equals("Cancelled")) {
                    throw new InvalidAppointmentException(
                        "Appointment " + appointmentId + " is already cancelled.");
                }
                a.cancel();
                System.out.println("Appointment " + appointmentId + " has been cancelled.");
                return;
            }
        }
        throw new InvalidAppointmentException("Appointment ID " + appointmentId + " not found.");
    }

    /** Return all appointments (confirmed + cancelled) */
    public ArrayList<Appointment> getAllAppointments() { return appointments; }

    /** Return only confirmed appointments */
    public ArrayList<Appointment> getConfirmedAppointments() {
        ArrayList<Appointment> confirmed = new ArrayList<>();
        for (Appointment a : appointments) {
            if (a.getStatus().equals("Confirmed")) confirmed.add(a);
        }
        return confirmed;
    }

    // Getter
    public String getHospitalName() { return hospitalName; }
}
