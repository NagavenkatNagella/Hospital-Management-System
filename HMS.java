import java.util.ArrayList;
import java.util.Scanner;

class Patient {
    int id;
    String name;
    int age;
    String disease;

    Patient(int id, String name, int age, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }

    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Age: " + age + " | Disease: " + disease;
    }
}

class Appointment {
    int patientId;
    String doctorName;
    String date;

    Appointment(int patientId, String doctorName, String date) {
        this.patientId = patientId;
        this.doctorName = doctorName;
        this.date = date;
    }

    public String toString() {
        return "Patient ID: " + patientId + " | Doctor: " + doctorName + " | Date: " + date;
    }
}

public class HMS {
    static ArrayList<Patient> patients = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();
    static int patientCounter = 1;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Hospital Management System ===");
            System.out.println("1. Register Patient");
            System.out.println("2. Book Appointment");
            System.out.println("3. Generate Bill");
            System.out.println("4. View Patients");
            System.out.println("5. View Appointments");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    registerPatient(sc);
                    break;
                case 2:
                    bookAppointment(sc);
                    break;
                case 3:
                    generateBill(sc);
                    break;
                case 4:
                    viewPatients();
                    break;
                case 5:
                    viewAppointments();
                    break;
                case 0:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);

        sc.close();
    }

    public static void registerPatient(Scanner sc) {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter disease: ");
        String disease = sc.nextLine();

        patients.add(new Patient(patientCounter++, name, age, disease));
        System.out.println("Patient registered successfully.");
    }

    public static void bookAppointment(Scanner sc) {
        System.out.print("Enter patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter doctor name: ");
        String doctor = sc.nextLine();
        System.out.print("Enter appointment date (DD/MM/YYYY): ");
        String date = sc.nextLine();

        appointments.add(new Appointment(id, doctor, date));
        System.out.println("Appointment booked successfully.");
    }

    public static void generateBill(Scanner sc) {
        System.out.print("Enter patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter consultation fee: ");
        double consultationFee = sc.nextDouble();
        System.out.print("Enter medicine charges: ");
        double medicineCharges = sc.nextDouble();
        System.out.print("Enter other charges: ");
        double otherCharges = sc.nextDouble();

        double total = consultationFee + medicineCharges + otherCharges;
        System.out.println("\n=== Bill Receipt ===");
        System.out.println("Patient ID: " + id);
        System.out.println("Consultation Fee: ₹" + consultationFee);
        System.out.println("Medicine Charges: ₹" + medicineCharges);
        System.out.println("Other Charges: ₹" + otherCharges);
        System.out.println("--------------------------");
        System.out.println("Total Bill: ₹" + total);
        System.out.println("==========================");
    }

    public static void viewPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients registered yet.");
            return;
        }
        System.out.println("\n--- Patient List ---");
        for (Patient p : patients) {
            System.out.println(p);
        }
    }

    public static void viewAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments booked yet.");
            return;
        }
        System.out.println("\n--- Appointments List ---");
        for (Appointment a : appointments) {
            System.out.println(a);
        }
    }
}
