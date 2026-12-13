import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
class PatientRecord<T1, T2> {
    private T1 patientID;
    private T2 doctorAssigned;
    public void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }
    public void displayRecord() {
        System.out.println("Patient ID: " + patientID + " | Doctor Assigned: " + doctorAssigned);
    }
}
public class HospitalPatientSystem {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        PatientRecord<String, String> alphanumericRecord = new PatientRecord<>();
        System.out.println("--- Enter Details for Alphanumeric Patient ID ---");
        System.out.print("Enter Alphanumeric Patient ID (e.g., PAT101): ");
        String alphaID = reader.readLine();
        System.out.print("Enter Assigned Doctor Name: ");
        String doctor1 = reader.readLine();
        alphanumericRecord.addRecord(alphaID, doctor1);
        PatientRecord<String, String> numericStringRecord = new PatientRecord<>();
        System.out.println("\n--- Enter Details for Numeric Patient ID ---");
        System.out.print("Enter Numeric Patient ID (e.g., 2045): ");
        String numID = reader.readLine();
        System.out.print("Enter Assigned Doctor Name: ");
        String doctor2 = reader.readLine();
        numericStringRecord.addRecord(numID, doctor2);
        System.out.println("\n=============================================");
        System.out.println("         HOSPITAL PATIENT RECORDS");
        System.out.println("=============================================");
        alphanumericRecord.displayRecord();
        numericStringRecord.displayRecord();
        System.out.println("=============================================");
    }
}