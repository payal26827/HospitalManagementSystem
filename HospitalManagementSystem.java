import java.util.ArrayList;
import java.util.Scanner;

class Doctor {
    int id;
    String name;
    String specialization;

    Doctor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    void display() {
        System.out.println(id + " | " + name + " | " + specialization);
    }
}

class Patient {
    int id;
    String name;
    int age;

    Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(id + " | " + name + " | Age: " + age);
    }
}

public class HospitalManagementSystem {

    static ArrayList<Doctor> doctors = new ArrayList<>();
    static ArrayList<Patient> patients = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Hospital Management System =====");
            System.out.println("1. Add Doctor");
            System.out.println("2. Add Patient");
            System.out.println("3. View Doctors");
            System.out.println("4. View Patients");
            System.out.println("5. Book Appointment");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Doctor ID: ");
                    int did = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Doctor Name: ");
                    String dname = sc.nextLine();

                    System.out.print("Specialization: ");
                    String spec = sc.nextLine();

                    doctors.add(new Doctor(did, dname, spec));
                    System.out.println("Doctor Added Successfully!");
                    break;

                case 2:
                    System.out.print("Patient ID: ");
                    int pid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Patient Name: ");
                    String pname = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();

                    patients.add(new Patient(pid, pname, age));
                    System.out.println("Patient Added Successfully!");
                    break;

                case 3:
                    System.out.println("\n--- Doctor List ---");
                    for (Doctor d : doctors) {
                        d.display();
                    }
                    break;

                case 4:
                    System.out.println("\n--- Patient List ---");
                    for (Patient p : patients) {
                        p.display();
                    }
                    break;

                case 5:
                    if (patients.isEmpty() || doctors.isEmpty()) {
                        System.out.println("Add at least one doctor and one patient first.");
                    } else {
                        System.out.print("Enter Patient ID: ");
                        int patientId = sc.nextInt();

                        System.out.print("Enter Doctor ID: ");
                        int doctorId = sc.nextInt();

                        System.out.println("Appointment Booked Successfully!");
                        System.out.println("Patient ID: " + patientId);
                        System.out.println("Doctor ID: " + doctorId);
                    }
                    break;

                case 6:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}