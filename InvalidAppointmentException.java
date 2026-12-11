/**
 * InvalidAppointmentException.java
 * Custom checked exception thrown when an appointment cannot be booked.
 * Demonstrates: Exception Handling (custom exception class)
 *
 * Use cases:
 *  - Doctor is not available
 *  - Patient or doctor ID not found
 *  - Appointment slot conflict
 *
 * Sample Output:
 * InvalidAppointmentException: Doctor Dr. Meena Sharma is not available for appointments.
 */
public class InvalidAppointmentException extends Exception {

    // Constructor that accepts a custom error message
    public InvalidAppointmentException(String message) {
        super(message);
    }

    // Constructor with cause (for wrapping other exceptions)
    public InvalidAppointmentException(String message, Throwable cause) {
        super(message, cause);
    }
}
