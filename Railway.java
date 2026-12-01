import java.util.InputMismatchException;
import java.util.Scanner;
class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String msg) {
        super(msg);
    }
}
class Reservation {
    boolean[] seats = new boolean[5];
    void reserveSeat(int seatNo) throws SeatAlreadyBookedException {
        if (seats[seatNo - 1]) {
            throw new SeatAlreadyBookedException("Seat " + seatNo + " is already booked!");
        }
        seats[seatNo - 1] = true;
        System.out.println("Seat " + seatNo + " reserved successfully.");
    }
}
public class Railway{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();
        for (int i = 0; i < 3; i++) {
            try {
                System.out.print("Enter seat number (1-5): ");
                int seatNo = sc.nextInt();
                r.reserveSeat(seatNo);
            } catch (SeatAlreadyBookedException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: Invalid seat number! Choose between 1 and 5.");
            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input! Please enter a numeric seat number.");
                sc.nextLine();
            } finally {
                System.out.println("Transaction completed.\n");
            }
        System.out.println("NAGSHETTY");
        System.out.println("1WN25CS141");    
        }
        sc.close();
    }
}