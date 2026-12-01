/*
Develop a Java program to create a class Reservation in Railway Reservation Management 
System with methods to reserve seats. The application should: Handle invalid seat 
numbers. Handle incorrect user input. Throw a custom exception Seat Already Booked 
Exception. Use multiple catch clauses. Use finally to display transaction completion 
status.
*/
import java.util.*;
class SeatAlreadyBookedException extends Exception{
    SeatAlreadyBookedException(String msg){
        super(msg);
    }
}
class  Reservation{
    boolean[] seats = new boolean[5];
    void reserveSeat(Scanner sc) throws SeatAlreadyBookedException{
        for(int i = 1; i <= 2; i++){
            int seat;
            System.out.print("Enter seat number : ");
            seat = sc.nextInt();
            if (seat > seats.length || seat <= 0) {
                throw new ArrayIndexOutOfBoundsException("Invalid Seat number");
            }
            else if(seats[seat-1]){
                throw new SeatAlreadyBookedException("Seat Already Booked");
            }
            else{
                seats[seat-1] = true;
                System.out.println("Seat " + seat + " booked successfully");
                System.out.println();

            }
        }
    }
}
public class LabProgram5 {
    public static void main(String[] args) {
        Reservation r1 = new Reservation();
        Scanner sc = new Scanner(System.in);
        try{
            r1.reserveSeat(sc);
        }
        catch(InputMismatchException e){
            System.out.println("Please enter an integer!");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }
        catch(SeatAlreadyBookedException e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("\nTransaction Completed\n");
        }
    }
}
