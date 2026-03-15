import dao.*;
import model.*;

import java.util.List;
//import java.sql.*;

public class Main {
    public Main() {
    }

    public static void main(String[] args) {

        PatientDAO dao = new PatientDAO();

        // ADD patients
//        dao.addPatient(new Patient("John Doe",   30, "Malaria", true));
//        dao.addPatient(new Patient("Jane Smith", 25, "Flu",     false));
//        dao.addPatient(new Patient("June Roberts", 22, "TB",     false));
//        dao.addPatient(new Patient("May Donalad", 75, "Hypertension",     false));
//        dao.addPatient(new Patient("Joey Tribiani", 95, "diabetes",     false));
//        dao.addPatient(new Patient("Lionel Sanches", 40, "Kidney stone",     false));
//        dao.addPatient(new Patient("Mayfair Peter", 12, "Flu",     false));
//        dao.addPatient(new Patient("Lizzy John", 55, "Malaria",     false));

        // GET all patients
        System.out.println("\n--- All Patients ---");
        List<Patient> patients = dao.getAllPatients();
        patients.forEach(System.out::println);

        // FIND one patient
        System.out.println("\n=== Find Patient ID 1 ===");
        Patient p = dao.findPatientById(1);
        System.out.println(p);

        // UPDATE diagnosis
        System.out.println("\n=== Update Diagnosis ===");
        dao.updateDiagnosis(1, "Typhoid");

        // GET admitted only
        System.out.println("\n=== Admitted Patients ===");
        dao.getAdmittedPatients().forEach(System.out::println);



        // UPDATE diagnosis
        System.out.println("\n=== Update Diagnosis ===");
        dao.updateDiagnosis(1, "Typhoid");

        DoctorDAO doctorDAO = new DoctorDAO();
//        doctorDAO.addDoctor(new Doctor("Ali","Cardiology", "Heart", 12000.0, 5,true));
//        doctorDAO.addDoctor(new Doctor("Hassan","Orthopedic", "Bones", 15000.0, 15,true));
//        doctorDAO.addDoctor(new Doctor("Manna","Pediatric", "Children", 8000.0, 2,true));
//        doctorDAO.addDoctor(new Doctor("Amina","Gynecology", "Woman reproduction", 10000.0, 8,true));

        // get ALL
        System.out.println("==== All the doctors =====");
        doctorDAO.getAllDoctors().forEach(System.out::println);

        // get by id
        System.out.println("=== FIND DOCTORS BY ID");
        System.out.println(doctorDAO.findDoctorById(1));

        // getDoctorsBySpecialty
        System.out.println("== Doctors by Specialty");
        doctorDAO.getDoctorSpecialty("Cardiology").forEach(System.out::println);

        // UPDATE SALARY
        System.out.println("\n=== Update Salary ===");
        doctorDAO.updateSalary(1, 95000);

        // DELETE

        System.out.println("\n=== Delete Doctor ===");
        doctorDAO.deleteDoctor(3);

        // GET ALL AGAIN
        System.out.println("\n=== Final Doctor List ===");
        doctorDAO.getAllDoctors().forEach(System.out::println);
        System.out.println("\n");


        NurseDAO nurseDAO = new NurseDAO();
//        nurseDAO.addNurse(new Nurse("Ali", "WARD A", "Surgery", "Morning", 5000.0, 3, true));
//        nurseDAO.addNurse(new Nurse("Sara", "Ward B", "Pediatric", "Afternoon", 7000.0, 5, true));
//        nurseDAO.addNurse(new Nurse("Amina", "Ward A", "Anaesthesia", "Night", 10000.0, 10, true));
//        nurseDAO.addNurse(new Nurse("Kelvin", "Ward C", "Surgery", "Morning", 6000.0, 4, true));

        // Finding all nurse
        System.out.println("===\n All Nurses ===");
        nurseDAO.getAllNurses().forEach(System.out::println);

        // find nurse by id
        System.out.println("\n=== Find nurse ID 3");
        System.out.println(nurseDAO.findNurseById(3));

        // find nurse by shift
        System.out.println("\n === Morning shift ===");
        nurseDAO.getNursesByShift("Morning").forEach(System.out::println);

        // find nurse by ward
        System.out.println("\n === Ward A nurse ===");
        nurseDAO.getNursesByWard("Ward A").forEach(System.out::println);


        // update salary
        System.out.println("\n === Update Salary ===");
        nurseDAO.updateSalary(1, 7000);

        // delete nurse
        System.out.println("\n ===  delete nurse ===");
        nurseDAO.deleteNurse(2);

        AppointmentDAO appointmentDAO = new AppointmentDAO();
//        appointmentDAO.addAppointment(new Appointment(1,1,2,"2022-01-02", "Completed", "Chest pain"));
//        appointmentDAO.addAppointment(new Appointment(2,2,1,"2022-01-03", "Scheduled", "fever"));
//        appointmentDAO.addAppointment(new Appointment(3,3,2,"2022-01-04", "Cancelled", "diabetes spike"));
//        appointmentDAO.addAppointment(new Appointment(4,4,4,"2022-01-01", "Completed", "Delivery"));

        /// GET ALL
        System.out.println("\n === Get All Appointments");
        appointmentDAO.getAllAppointments().forEach(System.out::println);

       // FIND BY ID
        System.out.println("\n Find appointment by id");
        System.out.println(appointmentDAO.findAppointmentById(2));

        // GET BY DOCTOR
        System.out.println("\n === GET BY DOCTOR ===");
        appointmentDAO.getAppointmentsByDoctor(2).forEach(System.out::println);

        // GET BY PATIENTS
        System.out.println("\n GET BY PATIENTS");
        appointmentDAO.getAppointmentsByPatient(4).forEach(System.out::println);

        // UPDATE STATUS
        System.out.println("\n === UPDATE STATUS");
        appointmentDAO.updateStatus(1, "Scheduled");

        // DELETE
        System.out.println("\n DELETE");
        appointmentDAO.deleteAppointment(1);

        System.out.println("\n === Get All Appointments");
        appointmentDAO.getAllAppointments().forEach(System.out::println);

        WardDAO wardDAO = new WardDAO();

//        wardDAO.addWard(new Ward("ICU", "Intensive Care",
//                10, 3, "Emergency", true));
//        wardDAO.addWard(new Ward("Ward A", "General",
//                20, 15, "General Medicine", true));
//        wardDAO.addWard(new Ward("Pediatric", "Children",
//                15, 15, "Pediatrics", false));

        System.out.println("\n=== All Wards ===");
        wardDAO.getAllWards().forEach(System.out::println);

        System.out.println("\n=== Find Ward ID 1 ===");
        System.out.println(wardDAO.findWardById(1));

        System.out.println("\n=== Emergency Wards ===");
        wardDAO.getWardsByDepartment("Emergency")
                .forEach(System.out::println);

        System.out.println("\n=== Available Wards ===");
        wardDAO.getAvailableWards().forEach(System.out::println);

        System.out.println("\n=== Update Occupancy ===");
        wardDAO.updateOccupancy(1, 4);

        System.out.println("\n=== Delete Ward ===");
        wardDAO.deleteWard(3);

        System.out.println("\n=== Final Ward List ===");
        wardDAO.getAllWards().forEach(System.out::println);
    }
}