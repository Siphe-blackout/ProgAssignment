import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

 class HospitalSystem {
    private static ArrayList<Patient> patients = new ArrayList<>();
    private static ArrayList<Inpatient> dischargeHistory = new ArrayList<>();
    private static Bed[][] beds = new Bed[4][5];
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeBeds();
        int choice;

        do {
            //Choice case for the menu
            displayMenu();
            choice = getIntInput("Enter your choice: ");

            switch(choice) {
                case 1: registerPatient(); break;
                case 2: searchPatient(); break;
                case 3: updatePatient(); break;
                case 4: deletePatient(); break;
                case 5: displayAllPatients(); break;
                case 6: assignBed(); break;
                case 7: dischargePatient(); break;
                case 8: displayBedStatus(); break;
                case 9: generateReports(); break;
                case 10: viewDischargeHistory(); break;
                case 11: System.out.println("Exiting system. Goodbye!"); break;
                default: System.out.println("Invalid choice. Please enter 1-11.");
            }
        } while(choice!= 11);
        scanner.close();
    }

    // Added this method because I was getting problems with inputs
    public static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
    public static void initializeBeds() {
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 5; j++)
                beds[i][j] = new Bed(i, j);
    }
     //The menu for the system
    public static void displayMenu() {
        System.out.println("\n========== HOSPITAL MANAGEMENT SYSTEM ==========");
        System.out.println("1. Register New Patient");
        System.out.println("2. Search Patient by ID");
        System.out.println("3. Update Patient Details");
        System.out.println("4. Delete Patient");
        System.out.println("5. Display All Patients");
        System.out.println("6. Assign Bed to Inpatient");
        System.out.println("7. Discharge Patient from Bed");
        System.out.println("8. Display Bed Status");
        System.out.println("9. Generate Hospital Reports");
        System.out.println("10. View Discharge History");
        System.out.println("11. Exit");
        System.out.println("=================================================");
    }

    public static void registerPatient() {
        System.out.println("\n--- Register New Patient ---");
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine();
        if (findPatientByID(id)!= null) {
            System.out.println("Error: Patient ID already exists!");
            return;
        }
        System.out.print("Enter First Name: ");
        String fname = scanner.nextLine();
        System.out.print("Enter Last Name: ");
        String lname = scanner.nextLine();

        int age = getIntInput("Enter Age: "); // FIXED
        if(age <= 0) {
            System.out.println("Invalid Age");
            return;
        }

        System.out.print("Enter Gender: ");
        String gender = scanner.nextLine();
        System.out.print("Enter Medical Condition: ");
        String condition = scanner.nextLine();

        int catChoice = getIntInput("Enter Category [1=INPATIENT, 2=OUTPATIENT, 3=EMERGENCY]: "); // FIXED

        Patient newPatient;
        if (catChoice == 1) newPatient = new Inpatient(id, fname, lname, age, gender, condition);
        else if (catChoice == 2) newPatient = new Patient(id, fname, lname, age, gender, condition, PatientCategory.OUTPATIENT);
        else newPatient = new Patient(id, fname, lname, age, gender, condition, PatientCategory.EMERGENCY);

        patients.add(newPatient);
        System.out.println("Patient registered successfully!");
    }

    public static void searchPatient() {
        System.out.print("\nEnter Patient ID to search: ");
        String id = scanner.nextLine();
        Patient found = findPatientByID(id);
        if (found!= null) found.displayDetails();
        else System.out.println("Patient not found!");
    }

    public static void updatePatient() {
        System.out.print("\nEnter Patient ID to update: ");
        String id = scanner.nextLine();
        Patient found = findPatientByID(id);
        if (found == null) {
            System.out.println("Patient not found!");
            return;
        }
        System.out.println("1. First Name 2. Last Name 3. Age 4. Gender 5. Medical Condition");
        int choice = getIntInput("Enter choice: "); // FIXED
        switch(choice) {
            case 1: System.out.print("New First Name: "); found.setFirstName(scanner.nextLine()); break;
            case 2: System.out.print("New Last Name: "); found.setLastName(scanner.nextLine()); break;
            case 3:
                int newAge = getIntInput("New Age: "); // FIXED
                if(newAge > 0) found.setAge(newAge);
                else System.out.println("Invalid Age");
                break;
            case 4: System.out.print("New Gender: "); found.setGender(scanner.nextLine()); break;
            case 5: System.out.print("New Medical Condition: "); found.setMedicalCondition(scanner.nextLine()); break;
            default: System.out.println("Invalid choice"); return;
        }
        System.out.println("Patient details updated successfully!");
    }

    public static void deletePatient() {
        System.out.print("\nEnter Patient ID to delete: ");
        String id = scanner.nextLine();
        Patient found = findPatientByID(id);
        if (found!= null) {
            patients.remove(found);
            System.out.println("Patient deleted successfully!");
        }
        else {
            System.out.println("Patient not found!");
        }
    }

    public static void displayAllPatients() {
        if (patients.isEmpty()) {
            System.out.println("\nNo patients registered yet.");
            return;
        }
        for (Patient p : patients) p.displayDetails();
    }

    public static Patient findPatientByID(String id) {
        for (Patient p : patients)
            if (p.getPatientID().equalsIgnoreCase(id)) return p;
        return null;
    }

    public static void assignBed() {
        System.out.print("\nEnter Patient ID: ");
        String id = scanner.nextLine();
        Patient p = findPatientByID(id);
        if (p == null) {
            System.out.println("Patient not found!");
            return;
        }
        if (p.getCategory()!= PatientCategory.INPATIENT) {
            System.out.println("Error: Only INPATIENTS can be assigned a bed!");
            return;
        }

        Inpatient ip = (Inpatient) p;
        if(ip.isCurrentlyAdmitted()){
            System.out.println("Patient already admitted!");
            return;
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (beds[i][j].isAvailable()) {
                    beds[i][j].assignPatient(p);
                    ip.admit(i, j);
                    System.out.printf("Bed assigned! Location: Row %d, Bed %d | Admission Date: %s\n", i+1, j+1, ip.getAdmissionDate());
                    return;
                }
            }
        }
        System.out.println("No beds available!");
    }

    public static void dischargePatient() {
        System.out.print("\nEnter Patient ID to discharge: ");
        String id = scanner.nextLine();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (!beds[i][j].isAvailable() && beds[i][j].getPatient().getPatientID().equals(id)) {
                    Inpatient ip = (Inpatient) beds[i][j].getPatient();
                    ip.discharge();
                    dischargeHistory.add(ip);
                    beds[i][j].dischargePatient();
                    System.out.printf("Patient %s discharged. Bed R%dC%d is now available. Discharge Date: %s\n", id, i+1, j+1, ip.getDischargeDate());
                    return;
                }
            }
        }
        System.out.println("Patient not found in any bed.");
    }

    public static void displayBedStatus() {
        System.out.println("\n--- Hospital Bed Status [4x5] ---");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) beds[i][j].displayBed();
            System.out.println();
        }
    }

    public static void generateReports() {
        System.out.println("\n========== HOSPITAL REPORTS ==========");
        int totalInpatients = 0, currentlyAdmitted = 0, availableBeds = 0;
        for(Patient p : patients) if(p.getCategory() == PatientCategory.INPATIENT) {
            totalInpatients++;
            if(((Inpatient)p).isCurrentlyAdmitted()) currentlyAdmitted++;
        }
        for(int i=0; i<4; i++) for(int j=0; j<5; j++) if(beds[i][j].isAvailable()) availableBeds++;
        long dischargedToday = dischargeHistory.stream().filter(ip -> ip.getDischargeDate().equals(LocalDate.now())).count();

        System.out.println("Total Patients: " + patients.size());
        System.out.println("Total Inpatients: " + totalInpatients);
        System.out.println("Currently Admitted: " + currentlyAdmitted);
        System.out.println("Available Beds: " + availableBeds + "/20");
        System.out.println("Discharged Today: " + dischargedToday);
        System.out.println("Total Discharged: " + dischargeHistory.size());
        System.out.println("======================================");
    }

    public static void viewDischargeHistory() {
        System.out.println("\n--- Discharge History ---");
        if(dischargeHistory.isEmpty()) {
            System.out.println("No patients discharged yet.");
            return;
        }
        for(Inpatient ip : dischargeHistory)
            System.out.printf("ID: %s | %s %s | Admit: %s | Discharge: %s | Bed: R%dC%d\n",
                    ip.getPatientID(), ip.getFirstName(), ip.getLastName(),
                    ip.getAdmissionDate(), ip.getDischargeDate(), ip.getBedRow()+1, ip.getBedCol()+1);
    }
}