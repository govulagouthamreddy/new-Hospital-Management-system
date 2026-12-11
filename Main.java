import java.util.Scanner;

/**
 * Main.java
 * Entry point of the Hospital Management System.
 * Provides a menu-driven console interface for all operations.
 *
 * Demonstrates:
 *  - Object creation and usage of all classes
 *  - Menu-driven program flow
 *  - Input handling with Scanner
 *  - Exception handling (via Receptionist methods)
 *
 * ─── Sample Run Output ───────────────────────────────────────────
 * =============================================
 *    Welcome to City Care Hospital System
 * =============================================
 * [System] 3 sample doctors pre-loaded.
 *
 * ========== HOSPITAL MANAGEMENT MENU ==========
 * 1. Register Patient
 * 2. Add Doctor
 * 3. View All Doctors
 * 4. Search Doctor by Specialization
 * 5. Book Appointment
 * 6. Cancel Appointment
 * 7. View All Appointments
 * 8. View Available Doctors
 * 9. Exit
 * ===============================================
 * Enter your choice: 1
 *
 * --- Register Patient ---
 * Enter Name   : Ravi Kumar
 * Enter Age    : 30
 * Enter Gender : Male
 * Enter Phone  : 9876543210
 * Patient registered! ID: P001
 *
 * Enter your choice: 5
 * --- Book Appointment ---
 * Enter Patient ID  : P001
 * Enter Doctor ID   : D001
 * Enter Date & Time (e.g. 2025-07-10 10:30): 2025-07-10 10:30
 * Appointment booked successfully!
 * Appointment [ID: A001, Patient: Ravi Kumar, Doctor: Dr. Arjun Rao,
 *              Date/Time: 2025-07-10 10:30, Status: Confirmed]
 * ─────────────────────────────────────────────────────────────────
 */
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create hospital and receptionist objects
        Hospital     hospital     = new Hospital("City Care Hospital");
        Receptionist receptionist = new Receptionist("R001", "Priya", hospital);

        // Welcome banner
        System.out.println("=============================================");
        System.out.println("   Welcome to " + hospital.getHospitalName());
        System.out.println("   Logged in as: " + receptionist.getName()
                           + " (" + receptionist.displayRole() + ")");
        System.out.println("=============================================");

        boolean running = true;

        while (running) {

            // ── Print menu ──────────────────────────────────────────────────
            System.out.println("\n========== HOSPITAL MANAGEMENT MENU ==========");
            System.out.println(" 1. Register Patient");
            System.out.println(" 2. Add Doctor");
            System.out.println(" 3. View All Doctors");
            System.out.println(" 4. Search Doctor by Specialization");
            System.out.println(" 5. Book Appointment");
            System.out.println(" 6. Cancel Appointment");
            System.out.println(" 7. View All Appointments");
            System.out.println(" 8. View Available Doctors");
            System.out.println(" 9. Exit");
            System.out.println("===============================================");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[Error] Please enter a valid number.");
                continue;
            }

            // ── Handle menu choice ─────────────────────────────────────────
            switch (choice) {

                // ── 1. Register Patient ────────────────────────────────────
                case 1:
                    System.out.println("\n--- Register Patient ---");
                    System.out.print("Enter Name   : ");
                    String pName = sc.nextLine().trim();

                    System.out.print("Enter Age    : ");
                    int age = 0;
                    try { age = Integer.parseInt(sc.nextLine().trim()); }
                    catch (NumberFormatException e) { System.out.println("[Error] Invalid age."); break; }

                    System.out.print("Enter Gender : ");
                    String gender = sc.nextLine().trim();

                    System.out.print("Enter Phone  : ");
                    String phone = sc.nextLine().trim();

                    String newId = hospital.registerPatient(pName, age, gender, phone);
                    System.out.println("Patient registered successfully! Assigned ID: " + newId);
                    break;

                // ── 2. Add Doctor ──────────────────────────────────────────
                case 2:
                    System.out.println("\n--- Add Doctor ---");
                    System.out.print("Enter Doctor ID       : ");
                    String dId = sc.nextLine().trim();

                    System.out.print("Enter Doctor Name     : ");
                    String dName = sc.nextLine().trim();

                    System.out.print("Enter Specialization  : ");
                    String spec = sc.nextLine().trim();

                    System.out.print("Is Available? (yes/no): ");
                    boolean avail = sc.nextLine().trim().equalsIgnoreCase("yes");

                    hospital.addDoctor(dId, dName, spec, avail);
                    System.out.println("Doctor added: " + dName + " [" + dId + "]");
                    break;

                // ── 3. View All Doctors ────────────────────────────────────
                case 3:
                    receptionist.viewAllDoctors();
                    break;

                // ── 4. Search Doctor by Specialization ────────────────────
                case 4:
                    System.out.println("\n--- Search Doctor by Specialization ---");
                    System.out.print("Enter specialization keyword: ");
                    String keyword = sc.nextLine().trim();
                    receptionist.searchDoctorBySpec(keyword);
                    break;

                // ── 5. Book Appointment ────────────────────────────────────
                case 5:
                    System.out.println("\n--- Book Appointment ---");

                    // Show available doctors first for reference
                    receptionist.viewAvailableSlots();

                    System.out.print("\nEnter Patient ID              : ");
                    String patId = sc.nextLine().trim();

                    System.out.print("Enter Doctor ID               : ");
                    String docId = sc.nextLine().trim();

                    System.out.print("Enter Date & Time (YYYY-MM-DD HH:MM): ");
                    String dt = sc.nextLine().trim();

                    receptionist.bookAppointment(patId, docId, dt);
                    break;

                // ── 6. Cancel Appointment ──────────────────────────────────
                case 6:
                    System.out.println("\n--- Cancel Appointment ---");
                    receptionist.viewAllAppointments(); // show list first

                    System.out.print("\nEnter Appointment ID to cancel: ");
                    String apptId = sc.nextLine().trim();
                    receptionist.cancelAppointment(apptId);
                    break;

                // ── 7. View All Appointments ───────────────────────────────
                case 7:
                    receptionist.viewAllAppointments();
                    break;

                // ── 8. View Available Doctors ──────────────────────────────
                case 8:
                    receptionist.viewAvailableSlots();
                    break;

                // ── 9. Exit ────────────────────────────────────────────────
                case 9:
                    System.out.println("\nThank you for using "
                                       + hospital.getHospitalName() + ". Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("[Error] Invalid choice. Please select 1–9.");
            }
        }

        sc.close();
    }
}
