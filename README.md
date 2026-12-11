# 🏥 Hospital Management System — Java Console Project
### College Mini Project | OOP Concepts Demonstrated

A menu-driven Java console application for a hospital front desk: register patients, manage doctors, and book or cancel appointments. Built to demonstrate core Object-Oriented Programming concepts.

> 💻 This is a console (terminal) program, so it has no web preview. See **How to Run** below.

---

## 📁 Project Structure (8 Java files + README)

```
HospitalManagementSystem/
├── Main.java                      ← Entry point, menu-driven interface
├── Patient.java                   ← Patient entity (Encapsulation)
├── Doctor.java                    ← Doctor entity (Encapsulation)
├── Appointment.java               ← Appointment record (Association)
├── Hospital.java                  ← Core data manager (ArrayList, business logic)
├── Receptionist.java              ← Extends StaffMember (Inheritance, Polymorphism)
├── StaffMember.java               ← Abstract base class (Abstraction)
└── InvalidAppointmentException.java ← Custom exception (Exception Handling)
```

---

## 🎓 OOP Concepts Covered

| Concept         | Where Used                                              |
|-----------------|----------------------------------------------------------|
| Encapsulation   | All entity classes (private fields + getters/setters)   |
| Inheritance     | `Receptionist extends StaffMember`                      |
| Polymorphism    | `displayRole()` overridden in `Receptionist`            |
| Abstraction     | `StaffMember` is abstract with abstract method          |
| Exception Handling | `InvalidAppointmentException` (custom checked exception) |
| ArrayList       | Patients, doctors, appointments stored dynamically      |

---

## ▶️ How to Run

### Option 1 — Any Java IDE (IntelliJ, Eclipse, VS Code)
1. Create a new Java project
2. Copy all 8 `.java` files into the `src/` folder
3. Run `Main.java`

### Option 2 — Command Line
```bash
# Navigate to the folder with all .java files
javac *.java
java Main
```

---

## 📋 Sample Menu Session

```
=============================================
   Welcome to City Care Hospital System
   Logged in as: Priya (Receptionist)
=============================================
[System] 3 sample doctors pre-loaded.

========== HOSPITAL MANAGEMENT MENU ==========
 1. Register Patient
 2. Add Doctor
 3. View All Doctors
 4. Search Doctor by Specialization
 5. Book Appointment
 6. Cancel Appointment
 7. View All Appointments
 8. View Available Doctors
 9. Exit
===============================================
Enter your choice: 3

--- All Doctors ---
Doctor [ID: D001, Name: Dr. Arjun Rao,    Specialization: Cardiology,  Available: Yes]
Doctor [ID: D002, Name: Dr. Meena Sharma, Specialization: Neurology,   Available: Yes]
Doctor [ID: D003, Name: Dr. Suresh Patil, Specialization: Orthopedics, Available: No]
```

### Booking a valid appointment:
```
Enter your choice: 5
Enter Patient ID              : P001
Enter Doctor ID               : D001
Enter Date & Time (YYYY-MM-DD HH:MM): 2025-07-10 10:30

Appointment booked successfully!
Appointment [ID: A001, Patient: Ravi Kumar, Doctor: Dr. Arjun Rao, Date/Time: 2025-07-10 10:30, Status: Confirmed]
```

### Trying to book with unavailable doctor (exception demo):
```
Enter Patient ID              : P001
Enter Doctor ID               : D003
Enter Date & Time: 2025-07-10 11:00

[Error] Cannot book appointment: Doctor Dr. Suresh Patil is not available for appointments.
```

---

## 🏥 Pre-Loaded Sample Doctors

| ID   | Name              | Specialization | Available |
|------|-------------------|----------------|-----------|
| D001 | Dr. Arjun Rao     | Cardiology     | Yes       |
| D002 | Dr. Meena Sharma  | Neurology      | Yes       |
| D003 | Dr. Suresh Patil  | Orthopedics    | No        |

---

## 👤 Author

**Govula Goutham Reddy** — B.Tech CSE, SR University

[GitHub](https://github.com/govulagouthamreddy) · [LinkedIn](https://www.linkedin.com/in/govulagouthamreddy)
