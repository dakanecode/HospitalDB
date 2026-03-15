import dao.*;
import model.*;

import java.util.List;
import java.util.Scanner;
public class MenuApp {

    static Scanner scanner = new Scanner(System.in);
    // DAOs — declared once, shared by all methods
    static PatientDAO patientDAO   = new PatientDAO();
    static DoctorDAO doctorDAO     = new DoctorDAO();
    static NurseDAO nurseDAO       = new NurseDAO();
    static AppointmentDAO appointmentDAO = new AppointmentDAO();
    static WardDAO wardDAO         = new WardDAO();
    public static void main(String[] args){
        System.out.println("=== Starting Hospital System === ");
        mainMenu();
    }

    // ============================================
    //              MAIN MENU
    // ============================================

    static void mainMenu(){
        while(true){
            System.out.println("------------------------------------------------------------------");
            System.out.println("               HOSPITAL MANAGEMENT SYSTEM                         ");
            System.out.println("-------------------------------------------------------------------");
            System.out.println("1. Manage Patients");
            System.out.println("2. Manage Doctors");
            System.out.println("3. Manage Nurses");
            System.out.println("4. Manage Appointments");
            System.out.println("5. Manage Wards");
            System.out.println("0. EXIT");
            System.out.println("---------------------------------------------------------------------");
            System.out.print("Enter a choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> patientMenu();
                case 2 -> doctorMenu();
                case 3 -> nurseMenu();
                case 4 -> appointmentMenu();
                case 5 -> wardMenu();
                case 0 -> {
                    System.out.println("Goodbye");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!!");
            }
        }
    }


    // ================================================
    //              PATIENT MENU
    // ===============================================
    static void patientMenu() {
        while (true) {
            System.out.println("========================================");
            System.out.println("            PATIENT MANAGEMENT          ");
            System.out.println("==========================================");
            System.out.println("1. Add Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Find Patient by ID");
            System.out.println("4. Update Diagnosis");
            System.out.println("5. Delete Patient");
            System.out.println("6. View Admitted Patients");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter a choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addPatient();
                case 2 -> viewAllPatients();
                case 3 -> findPatientById();
                case 4 -> updateDiagnosis();
                case 5 -> deletePatient();
                case 6 -> viewAdmittedPatients();
                case 0 -> {
                    return;
                }
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }

    // ADD PATIENT
    static void addPatient() {
        System.out.println("\n--- Add New Patient ---");
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Diagnosis: ");
        String diagnosis = scanner.nextLine();

        System.out.print("Admitted (true/false): ");
        boolean admitted = scanner.nextBoolean();
        scanner.nextLine();

        patientDAO.addPatient(new Patient(name, age, diagnosis, admitted));
    }

    // VIEW ALL PATIENTS
    static void viewAllPatients() {
        System.out.println("\n--- All Patients ---");
        patientDAO.getAllPatients().forEach(System.out::println);
    }

    // FIND PATIENT BY ID
    static void findPatientById() {
        System.out.println("\n--- Find Patient ---");
        System.out.print("Enter Patient ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Patient p = patientDAO.findPatientById(id);
        if (p != null) {
            System.out.println(p);
        } else {
            System.out.println("❌ Patient not found!");
        }
    }

    // UPDATE DIAGNOSIS
    static void updateDiagnosis() {
        System.out.println("\n--- Update Diagnosis ---");
        System.out.print("Enter Patient ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("New Diagnosis: ");
        String diagnosis = scanner.nextLine();

        patientDAO.updateDiagnosis(id, diagnosis);
    }

    // DELETE PATIENT
    static void deletePatient() {
        System.out.println("\n--- Delete Patient ---");
        System.out.print("Enter Patient ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        patientDAO.deletePatient(id);
    }

    // VIEW ADMITTED PATIENTS
    static void viewAdmittedPatients() {
        System.out.println("\n--- Admitted Patients ---");
        patientDAO.getAdmittedPatients().forEach(System.out::println);
    }


    // ==============================================
    //             DOCTOR MENU
    // ==============================================
    static void doctorMenu(){
        while(true){
            System.out.println("====================================");
            System.out.println("        DOCTOR MENU                 ");
            System.out.println("======================================");
            System.out.println("1: Add Doctor");
            System.out.println("2: View All Doctors");
            System.out.println("3: Find doctor by id");
            System.out.println("4: Get doctor by specialty");
            System.out.println("5: Update salary");
            System.out.println("6: Delete Doctor");
            System.out.println("0: Back to Main Menu");
            System.out.print("Enter a choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case 1 -> addDoctor();
                case 2 -> viewAllDoctors();
                case 3 -> findDoctorById();
                case 4 -> getDoctorBySpecialty();
                case 5 -> updateSalary();
                case 6 -> deleteDoctor();
                case 0 -> {return;}
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }
    // add a doctor
    static void addDoctor() {
        System.out.println("\n--- Add New Doctor ---");
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("specialty: ");
        String specialty = scanner.nextLine();
        System.out.print("Department: ");
        String department = scanner.nextLine();
        System.out.print("Salary: ");
        double salary = scanner.nextDouble();
        scanner.nextLine();
        System.out.print(" Years_experience: ");
        int yearsExperience = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Active(true/false): ");
        boolean isActive = scanner.nextBoolean();
        scanner.nextLine();

        doctorDAO.addDoctor(new Doctor(name, specialty, department, salary,yearsExperience,isActive));
    }
    // VIEW ALL doctors
    static void viewAllDoctors() {
        System.out.println("\n--- All Doctors ---");
        doctorDAO.getAllDoctors().forEach(System.out::println);
    }

    // FIND DOCTOR BY ID
    static void findDoctorById() {
        System.out.println("\n--- Find Doctor ---");
        System.out.print("Enter Doctor ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Doctor d = doctorDAO.findDoctorById(id);
        if (d != null) {
            System.out.println(d);
        } else {
            System.out.println("❌ Doctor not found!");
        }
    }
    // find doctor by specialty
    static void getDoctorBySpecialty() {
        System.out.println("\n--- Find Doctor ---");
        System.out.print("Enter Doctor Specialty: ");
        String specialty = scanner.nextLine();

        List<Doctor> doctors = doctorDAO.getDoctorSpecialty(specialty);

        if (doctors.isEmpty()) {
            System.out.println("❌ No doctors found!");
        } else {
            doctors.forEach(System.out::println);
        }
    }


    static void updateSalary() {
        System.out.println("\n--- update salary ---");
        System.out.print("Enter  ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter new Salary: ");
        double salary = scanner.nextDouble();
        scanner.nextLine();
        doctorDAO.updateSalary(id, salary);

    }
    static void deleteDoctor() {
        System.out.println("\n--- Delete Doctor ---");
        System.out.print("Enter Doctor ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        doctorDAO.deleteDoctor(id);
    }


    // ==================================================
    //              NURSE MENU
    //===================================================
    static void nurseMenu() {
        while (true) {
            System.out.println("\n====================================");
            System.out.println("           NURSE MENU               ");
            System.out.println("====================================");
            System.out.println("1. Add Nurse");
            System.out.println("2. View All Nurses");
            System.out.println("3. Find Nurse by ID");
            System.out.println("4. Get Nurses by Shift");
            System.out.println("5. Get Nurses by Ward");
            System.out.println("6. Update Salary");
            System.out.println("7. Delete Nurse");
            System.out.println("0. Back to Main Menu");
            System.out.println("====================================");
            System.out.print("Enter a choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addNurse();
                case 2 -> viewAllNurses();
                case 3 -> findNurseById();
                case 4 -> getNursesByShift();
                case 5 -> getNursesByWard();
                case 6 -> updateNurseSalary();
                case 7 -> deleteNurse();
                case 0 -> { return; }
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }

    static void addNurse() {
        System.out.println("\n--- Add New Nurse ---");
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Department: ");
        String department = scanner.nextLine();
        System.out.print("Assigned Ward: ");
        String assignedWard = scanner.nextLine();
        System.out.print("Shift (Morning/Afternoon/Night): ");
        String shift = scanner.nextLine();
        System.out.print("Salary: ");
        double salary = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Years Experience: ");
        int yearsExperience = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Active (true/false): ");
        boolean isActive = scanner.nextBoolean();
        scanner.nextLine();

        nurseDAO.addNurse(new Nurse(name, department, assignedWard,
                shift, salary, yearsExperience, isActive));
    }

    static void viewAllNurses() {
        System.out.println("\n--- All Nurses ---");
        nurseDAO.getAllNurses().forEach(System.out::println);
    }

    static void findNurseById() {
        System.out.println("\n--- Find Nurse ---");
        System.out.print("Enter Nurse ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Nurse n = nurseDAO.findNurseById(id);
        if (n != null) {
            System.out.println(n);
        } else {
            System.out.println("❌ Nurse not found!");
        }
    }

    static void getNursesByShift() {
        System.out.println("\n--- Nurses by Shift ---");
        System.out.print("Enter Shift (Morning/Afternoon/Night): ");
        String shift = scanner.nextLine();

        List<Nurse> nurses = nurseDAO.getNursesByShift(shift);
        if (nurses.isEmpty()) {
            System.out.println("❌ No nurses found!");
        } else {
            nurses.forEach(System.out::println);
        }
    }

    static void getNursesByWard() {
        System.out.println("\n--- Nurses by Ward ---");
        System.out.print("Enter Ward: ");
        String ward = scanner.nextLine();

        List<Nurse> nurses = nurseDAO.getNursesByWard(ward);
        if (nurses.isEmpty()) {
            System.out.println("❌ No nurses found!");
        } else {
            nurses.forEach(System.out::println);
        }
    }

    static void updateNurseSalary() {
        System.out.println("\n--- Update Nurse Salary ---");
        System.out.print("Enter Nurse ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter New Salary: ");
        double salary = scanner.nextDouble();
        scanner.nextLine();
        nurseDAO.updateSalary(id, salary);
    }

    static void deleteNurse() {
        System.out.println("\n--- Delete Nurse ---");
        System.out.print("Enter Nurse ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        nurseDAO.deleteNurse(id);
    }
    // =================================================
    //              APPOINTMENT MENU
    // =================================================
    static void appointmentMenu() {
        while (true) {
            System.out.println("\n====================================");
            System.out.println("       APPOINTMENT MENU             ");
            System.out.println("====================================");
            System.out.println("1. Add Appointment");
            System.out.println("2. View All Appointments");
            System.out.println("3. Find Appointment by ID");
            System.out.println("4. Get Appointments by Doctor");
            System.out.println("5. Get Appointments by Patient");
            System.out.println("6. Update Status");
            System.out.println("7. Delete Appointment");
            System.out.println("0. Back to Main Menu");
            System.out.println("====================================");
            System.out.print("Enter a choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addAppointment();
                case 2 -> viewAllAppointments();
                case 3 -> findAppointmentById();
                case 4 -> getAppointmentsByDoctor();
                case 5 -> getAppointmentsByPatient();
                case 6 -> updateAppointmentStatus();
                case 7 -> deleteAppointment();
                case 0 -> { return; }
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }

    static void addAppointment() {
        System.out.println("\n--- Add New Appointment ---");
        System.out.print("Patient ID: ");
        int patientId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Doctor ID: ");
        int doctorId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Date Time (e.g. 2026-03-18 09:00): ");
        String dateTime = scanner.nextLine();
        System.out.print("Status (Scheduled/Completed/Cancelled): ");
        String status = scanner.nextLine();
        System.out.print("Reason: ");
        String reason = scanner.nextLine();

        appointmentDAO.addAppointment(
                new Appointment(patientId, doctorId, dateTime, status, reason));
    }

    static void viewAllAppointments() {
        System.out.println("\n--- All Appointments ---");
        appointmentDAO.getAllAppointments().forEach(System.out::println);
    }

    static void findAppointmentById() {
        System.out.println("\n--- Find Appointment ---");
        System.out.print("Enter Appointment ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Appointment a = appointmentDAO.findAppointmentById(id);
        if (a != null) {
            System.out.println(a);
        } else {
            System.out.println("❌ Appointment not found!");
        }
    }

    static void getAppointmentsByDoctor() {
        System.out.println("\n--- Appointments by Doctor ---");
        System.out.print("Enter Doctor ID: ");
        int doctorId = scanner.nextInt();
        scanner.nextLine();

        List<Appointment> appointments =
                appointmentDAO.getAppointmentsByDoctor(doctorId);
        if (appointments.isEmpty()) {
            System.out.println("❌ No appointments found!");
        } else {
            appointments.forEach(System.out::println);
        }
    }

    static void getAppointmentsByPatient() {
        System.out.println("\n--- Appointments by Patient ---");
        System.out.print("Enter Patient ID: ");
        int patientId = scanner.nextInt();
        scanner.nextLine();

        List<Appointment> appointments =
                appointmentDAO.getAppointmentsByPatient(patientId);
        if (appointments.isEmpty()) {
            System.out.println("❌ No appointments found!");
        } else {
            appointments.forEach(System.out::println);
        }
    }

    static void updateAppointmentStatus() {
        System.out.println("\n--- Update Appointment Status ---");
        System.out.print("Enter Appointment ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("New Status (Scheduled/Completed/Cancelled): ");
        String status = scanner.nextLine();
        appointmentDAO.updateStatus(id, status);
    }

    static void deleteAppointment() {
        System.out.println("\n--- Delete Appointment ---");
        System.out.print("Enter Appointment ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        appointmentDAO.deleteAppointment(id);
    }
    // ==================================================
    //          WARD MENU
    // ==================================================
    static void wardMenu() {
        while (true) {
            System.out.println("\n====================================");
            System.out.println("           WARD MENU                ");
            System.out.println("====================================");
            System.out.println("1. Add Ward");
            System.out.println("2. View All Wards");
            System.out.println("3. Find Ward by ID");
            System.out.println("4. Get Wards by Department");
            System.out.println("5. View Available Wards");
            System.out.println("6. Update Occupancy");
            System.out.println("7. Delete Ward");
            System.out.println("0. Back to Main Menu");
            System.out.println("====================================");
            System.out.print("Enter a choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addWard();
                case 2 -> viewAllWards();
                case 3 -> findWardById();
                case 4 -> getWardsByDepartment();
                case 5 -> viewAvailableWards();
                case 6 -> updateWardOccupancy();
                case 7 -> deleteWard();
                case 0 -> { return; }
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }

    static void addWard() {
        System.out.println("\n--- Add New Ward ---");
        System.out.print("Ward Name: ");
        String wardName = scanner.nextLine();
        System.out.print("Ward Type: ");
        String wardType = scanner.nextLine();
        System.out.print("Capacity: ");
        int capacity = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Current Occupancy: ");
        int currentOccupancy = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Department: ");
        String department = scanner.nextLine();
        System.out.print("Active (true/false): ");
        boolean isActive = scanner.nextBoolean();
        scanner.nextLine();

        wardDAO.addWard(new Ward(wardName, wardType, capacity,
                currentOccupancy, department, isActive));
    }

    static void viewAllWards() {
        System.out.println("\n--- All Wards ---");
        wardDAO.getAllWards().forEach(System.out::println);
    }

    static void findWardById() {
        System.out.println("\n--- Find Ward ---");
        System.out.print("Enter Ward ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Ward w = wardDAO.findWardById(id);
        if (w != null) {
            System.out.println(w);
        } else {
            System.out.println("❌ Ward not found!");
        }
    }

    static void getWardsByDepartment() {
        System.out.println("\n--- Wards by Department ---");
        System.out.print("Enter Department: ");
        String department = scanner.nextLine();

        List<Ward> wards = wardDAO.getWardsByDepartment(department);
        if (wards.isEmpty()) {
            System.out.println("❌ No wards found!");
        } else {
            wards.forEach(System.out::println);
        }
    }

    static void viewAvailableWards() {
        System.out.println("\n--- Available Wards ---");
        List<Ward> wards = wardDAO.getAvailableWards();
        if (wards.isEmpty()) {
            System.out.println("❌ No available wards!");
        } else {
            wards.forEach(System.out::println);
        }
    }

    static void updateWardOccupancy() {
        System.out.println("\n--- Update Ward Occupancy ---");
        System.out.print("Enter Ward ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter New Occupancy: ");
        int occupancy = scanner.nextInt();
        scanner.nextLine();
        wardDAO.updateOccupancy(id, occupancy);
    }

    static void deleteWard() {
        System.out.println("\n--- Delete Ward ---");
        System.out.print("Enter Ward ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        wardDAO.deleteWard(id);
    }
}
