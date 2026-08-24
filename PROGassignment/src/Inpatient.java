import java.time.LocalDate;

public class Inpatient extends Patient {
    private LocalDate admissionDate;
    private LocalDate dischargeDate;
    private int bedRow = -1;
    private int bedCol = -1;

    public Inpatient(String patientID, String firstName, String lastName, int age,
                     String gender, String medicalCondition) {
        super(patientID, firstName, lastName, age, gender, medicalCondition, PatientCategory.INPATIENT);
    }

    public void admit(int row, int col) {
        this.admissionDate = LocalDate.now();
        this.bedRow = row;
        this.bedCol = col;
    }

    public void discharge() {
        this.dischargeDate = LocalDate.now();
    }

    public LocalDate getAdmissionDate() { return admissionDate; }
    public LocalDate getDischargeDate() { return dischargeDate; }
    public int getBedRow() { return bedRow; }
    public int getBedCol() { return bedCol; }

    public boolean isCurrentlyAdmitted() {
        return admissionDate!= null && dischargeDate == null;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.printf("Admission Date : %s\n", admissionDate!= null? admissionDate : "Not Admitted");
        System.out.printf("Discharge Date : %s\n", dischargeDate!= null? dischargeDate : "Not Discharged");
        if(bedRow!= -1) System.out.printf("Bed Location : Row %d, Bed %d\n", bedRow+1, bedCol+1);
        System.out.println("--------------------------------------------------");
    }
}