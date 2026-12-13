import java.util.Scanner;
enum Result {
    PASS, FAIL, ABSENT
}
class Student {
    String usn, name;
    Integer marks;
    Result status;
    void calculateResult() {
        int m = marks;
        if (m == -1) {
            status = Result.ABSENT;
        } else if (m >= 40) {
            status = Result.PASS;
        } else {
            status = Result.FAIL;
        }
    }
    void display() {
        System.out.println("\n--- Examination Result ---");
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Result: " + status);
    }
}
public class ExamResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s = new Student();
        System.out.print("Enter USN: ");
        s.usn = sc.nextLine();
        System.out.print("Enter Name: ");
        s.name = sc.nextLine();
        System.out.print("Enter Marks (-1 for absent): ");
        int m = sc.nextInt();
        s.marks = m;
        s.calculateResult();
        s.display();
        sc.close();
    }
}