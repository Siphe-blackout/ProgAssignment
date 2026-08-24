import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.time.LocalDate;

 public class UnitTest {

    private Patient p1;
    private Inpatient ip1;
    private Bed bed1;

    @Before
    public void setUp() {
        p1 = new Patient("P001", "John", "Doe", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        ip1 = new Inpatient("P002", "Jane", "Smith", 45, "Female", "Surgery");
        bed1 = new Bed(0, 0);
    }

    @Test
    public void testPatientCreation() {
        assertEquals("P001", p1.getPatientID());
        assertEquals("John", p1.getFirstName());
        assertEquals("Doe", p1.getLastName());
        assertEquals(30, p1.getAge());
        assertEquals("Male", p1.getGender());
        assertEquals("Flu", p1.getMedicalCondition());
        assertEquals(PatientCategory.OUTPATIENT, p1.getCategory());
    }

    @Test
    public void testPatientSetters() {
        p1.setFirstName("Mike");
        p1.setAge(35);
        p1.setMedicalCondition("Cold");

        assertEquals("Mike", p1.getFirstName());
        assertEquals(35, p1.getAge());
        assertEquals("Cold", p1.getMedicalCondition());
    }

    @Test
    public void testInpatientAdmit() {
        ip1.admit(1, 2);
        assertEquals(LocalDate.now(), ip1.getAdmissionDate());
        assertEquals(1, ip1.getBedRow());
        assertEquals(2, ip1.getBedCol());
        assertTrue(ip1.isCurrentlyAdmitted());
        assertNull(ip1.getDischargeDate());
    }

    @Test
    public void testInpatientDischarge() {
        ip1.admit(0, 0);
        ip1.discharge();
        assertEquals(LocalDate.now(), ip1.getDischargeDate());
        assertFalse(ip1.isCurrentlyAdmitted());
    }

    @Test
    public void testBedInitiallyAvailable() {
        assertTrue(bed1.isAvailable());
        assertNull(bed1.getPatient());
    }

    @Test
    public void testBedAssignAndDischarge() {
        bed1.assignPatient(ip1);
        assertFalse(bed1.isAvailable());
        assertEquals(ip1, bed1.getPatient());

        bed1.dischargePatient();
        assertTrue(bed1.isAvailable());
        assertNull(bed1.getPatient());
    }

    @Test
    public void testInpatientIsInstanceOfPatient() {
        // Test Polymorphism / Inheritance
        assertTrue(ip1 instanceof Patient);
        assertEquals(PatientCategory.INPATIENT, ip1.getCategory());
    }

    @Test
    public void testBedLocationAfterAdmit() {
        ip1.admit(3, 4);
        assertEquals(3, ip1.getBedRow());
        assertEquals(4, ip1.getBedCol());
    }
}