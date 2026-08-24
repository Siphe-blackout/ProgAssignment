public class Bed {
    private int row;
    private int col;
    private BedStatus status;
    private Patient patient;

    //Constructor for Bed class
    public Bed(int row, int col) {
        this.row = row;
        this.col = col;
        this.status = BedStatus.AVAILABLE;
        this.patient = null;
    }

    public void assignPatient(Patient patient) {
        this.patient = patient;
        this.status = BedStatus.OCCUPIED;
    }

    public void dischargePatient() {
        this.patient = null;
        this.status = BedStatus.AVAILABLE;
    }

    public boolean isAvailable() { return status == BedStatus.AVAILABLE; }
    public Patient getPatient() { return patient; }

    public void displayBed() {
        if (status == BedStatus.AVAILABLE) {
            System.out.printf("[R%dC%d: AVAILABLE] ", row+1, col+1);
        } else {
            System.out.printf("[R%dC%d: OCCUPIED by %s] ", row+1, col+1, patient.getPatientID());
        }
    }
}