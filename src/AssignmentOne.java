// AssignmentOne.java
import java.util.ArrayList;



public class AssignmentOne {
    private static ArrayList<Appointment> appointments = new ArrayList<>();

    public static void main(String[] args) {
        // ============================================
        // Part 3 – Using classes and objects
        // ============================================
        System.out.println("// Part 3 – Using classes and objects");

        // Create three GeneralPractitioner objects
        GeneralPractitioner gp1 = new GeneralPractitioner(101, "Dr. Alice Smith", "General Medicine", 5);
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "Dr. Bob Johnson", "Family Practice", 8);
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "Dr. Carol Williams", "Primary Care", 3);

        // Create two Cardiologist objects (other health professional type)
        Cardiologist cardio1 = new Cardiologist(201, "Dr. David Wilson", "Cardiology", "Interventional");
        Cardiologist cardio2 = new Cardiologist(202, "Dr. Eva Brown", "Cardiology", "Electrophysiology");

        // Print details of all health professionals
        System.out.println("\n=== Health Professionals Details ===");
        gp1.printDetails();
        gp2.printDetails();
        gp3.printDetails();
        cardio1.printDetails();
        cardio2.printDetails();

        System.out.println("---");

        // ============================================
        // Part 5 – Collection of appointments
        // ============================================
        System.out.println("// Part 5 – Collection of appointments");

        // Create appointments with general practitioners
        createAppointment("John Miller", "0412345678", "09:00", gp1);
        createAppointment("Sarah Chen", "0498765432", "10:30", gp2);

        // Create appointments with other health professional type
        createAppointment("Michael Zhang", "0411223344", "14:00", cardio1);
        createAppointment("Lisa Garcia", "0433221100", "15:30", cardio2);

        // Print existing appointments
        System.out.println("\n=== All Appointments ===");
        printExistingAppointments();

        // Cancel one appointment
        System.out.println("\n=== Cancelling Appointment ===");
        cancelBooking("0498765432");

        // Print appointments again to show updated list
        System.out.println("\n=== Updated Appointments ===");
        printExistingAppointments();

        System.out.println("---");
    }

    // ============================================
    // Part 1 – Base class: HealthProfessional
    // ============================================


    static class HealthProfessional {
        // Required instance variables
        private int id;  // numbers only
        private String name;

        // Another relevant instance variable for basic information
        private String department;

        // Default constructor
        public HealthProfessional() {
            this.id = 0;
            this.name = "Unknown";
            this.department = "General";
        }

        // Second constructor that initializes all instance variables
        public HealthProfessional(int id, String name, String department) {
            this.id = id;
            this.name = name;
            this.department = department;
        }

        // Method that prints all instance variables
        public void printDetails() {
            System.out.println("Health Professional Details:");
            System.out.println("  ID: " + id);
            System.out.println("  Name: " + name);
            System.out.println("  Department: " + department);
        }

        // Getters and setters
        public int getId() { return id; }
        public String getName() { return name; }
        public String getDepartment() { return department; }

        public void setId(int id) { this.id = id; }
        public void setName(String name) { this.name = name; }
        public void setDepartment(String department) { this.department = department; }
    }

    // ============================================
    // Part 2 – Child classes
    // ============================================


    static class GeneralPractitioner extends HealthProfessional {
        // Additional instance variable to differentiate from other health professionals
        private int yearsInPractice;

        // Default constructor
        public GeneralPractitioner() {
            super();
            this.yearsInPractice = 0;
        }

        // Constructor that initializes all instance variables (including base class)
        public GeneralPractitioner(int id, String name, String department, int yearsInPractice) {
            super(id, name, department);
            this.yearsInPractice = yearsInPractice;
        }

        // Method that prints health professional details including type
        @Override
        public void printDetails() {
            System.out.println("=== General Practitioner ===");
            super.printDetails();
            System.out.println("  Years in Practice: " + yearsInPractice);
            System.out.println("  Type: General Practitioner");
            System.out.println();
        }

        // Additional method specific to General Practitioner
        public String getPracticeLevel() {
            if (yearsInPractice < 3) return "Junior";
            else if (yearsInPractice < 10) return "Experienced";
            else return "Senior";
        }

        // Getters and setters
        public int getYearsInPractice() { return yearsInPractice; }
        public void setYearsInPractice(int yearsInPractice) {
            this.yearsInPractice = yearsInPractice;
        }
    }


    static class Cardiologist extends HealthProfessional {
        // Additional instance variable to differentiate from general practitioners
        private String specialization;

        // Default constructor
        public Cardiologist() {
            super();
            this.specialization = "General Cardiology";
        }

        // Constructor that initializes all instance variables (including base class)
        public Cardiologist(int id, String name, String department, String specialization) {
            super(id, name, department);
            this.specialization = specialization;
        }

        // Method that prints health professional details including type
        @Override
        public void printDetails() {
            System.out.println("=== Cardiologist ===");
            super.printDetails();
            System.out.println("  Specialization: " + specialization);
            System.out.println("  Type: Cardiologist");
            System.out.println();
        }

        // Additional method specific to Cardiologist
        public boolean canPerformSurgery() {
            return specialization.equals("Interventional");
        }

        // Getters and setters
        public String getSpecialization() { return specialization; }
        public void setSpecialization(String specialization) {
            this.specialization = specialization;
        }
    }

    // ============================================
    // Part 4 – Appointment class
    // ============================================


    static class Appointment {
        // Instance variables for patient details
        private String patientName;
        private String patientMobile;

        // Instance variable for preferred time slot
        private String timeSlot;

        // The selected doctor (can be any HealthProfessional subtype due to polymorphism)
        private HealthProfessional doctor;

        // Default constructor
        public Appointment() {
            this.patientName = "Unknown";
            this.patientMobile = "0000000000";
            this.timeSlot = "00:00";
            this.doctor = new HealthProfessional();
        }

        // Second constructor that initializes all instance variables
        public Appointment(String patientName, String patientMobile, String timeSlot, HealthProfessional doctor) {
            this.patientName = patientName;
            this.patientMobile = patientMobile;
            this.timeSlot = timeSlot;
            this.doctor = doctor;
        }

        // Method that prints all instance variables
        public void printDetails() {
            System.out.println("Appointment Details:");
            System.out.println("  Patient: " + patientName);
            System.out.println("  Mobile: " + patientMobile);
            System.out.println("  Time: " + timeSlot);
            System.out.println("  Doctor: " + doctor.getName());
            System.out.println("  Doctor Type: " + getDoctorType());
        }

        // Helper method to get doctor type
        private String getDoctorType() {
            if (doctor instanceof GeneralPractitioner) return "General Practitioner";
            else if (doctor instanceof Cardiologist) return "Cardiologist";
            else return "Health Professional";
        }

        // Getters and setters
        public String getPatientName() { return patientName; }
        public String getPatientMobile() { return patientMobile; }
        public String getTimeSlot() { return timeSlot; }
        public HealthProfessional getDoctor() { return doctor; }

        public void setPatientName(String patientName) { this.patientName = patientName; }
        public void setPatientMobile(String patientMobile) { this.patientMobile = patientMobile; }
        public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }
        public void setDoctor(HealthProfessional doctor) { this.doctor = doctor; }
    }

    // ============================================
    // Part 5 – Methods for appointment management
    // ============================================


    public static void createAppointment(String patientName, String patientMobile,
                                         String timeSlot, HealthProfessional doctor) {
        // Validate all required information is supplied
        if (patientName == null || patientName.trim().isEmpty()) {
            System.out.println("Error: Patient name is required.");
            return;
        }
        if (patientMobile == null || patientMobile.trim().isEmpty()) {
            System.out.println("Error: Patient mobile is required.");
            return;
        }
        if (timeSlot == null || timeSlot.trim().isEmpty()) {
            System.out.println("Error: Time slot is required.");
            return;
        }
        if (doctor == null) {
            System.out.println("Error: Doctor is required.");
            return;
        }

        // Create and add the appointment
        Appointment newAppointment = new Appointment(patientName, patientMobile, timeSlot, doctor);
        appointments.add(newAppointment);
        System.out.println("✓ Appointment created for " + patientName + " with " + doctor.getName());
    }


    public static void printExistingAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No existing appointments.");
            return;
        }

        System.out.println("Total appointments: " + appointments.size());
        for (int i = 0; i < appointments.size(); i++) {
            System.out.println("\nAppointment " + (i + 1) + ":");
            appointments.get(i).printDetails();
        }
    }


    public static void cancelBooking(String patientMobile) {
        if (patientMobile == null || patientMobile.trim().isEmpty()) {
            System.out.println("Error: Mobile number must be provided.");
            return;
        }

        boolean found = false;
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getPatientMobile().equals(patientMobile)) {
                String patientName = appointments.get(i).getPatientName();
                appointments.remove(i);
                System.out.println("✓ Appointment cancelled for: " + patientName + " (" + patientMobile + ")");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Error: No appointment found for mobile number: " + patientMobile);
        }
    }
}