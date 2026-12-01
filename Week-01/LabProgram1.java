/*
Develop a Java program to create a class Student with members USN and Name. 
Include methods to accept and display student details. 
Create multiple student objects and display their information.
*/
import java.util.Scanner;
class student{
    int usn;
    String name;
    void acceptDetails(Scanner sc){
        System.out.print("Enter your USN : ");
        usn = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter your Name : ");
        name = sc.nextLine();
    }
    void displayDetails(){
        System.out.println("USN : " + usn);
        System.out.println("Name : " + name);
    }
}
public class LabProgram1 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        student s1 = new student();
        student s2 = new student();
        s1.acceptDetails(sc);
        s1.displayDetails();
        s2.acceptDetails(sc);
        s2.displayDetails();
    }
}
