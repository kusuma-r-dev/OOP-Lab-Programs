/*
Develop a Java program to create an interface Parking Charge containing the 
methods calculate Charge() and display Parking Details(). 
Create a class Vehicle Parking with members Vehicle Number, Vehicle Type, 
and Parking Hours. Derive the classes Two Wheeler and Four Wheeler from 
Vehicle Parking and implement the interface. Calculate the parking charge 
as follows: For Two Wheeler, charge Rs. 20 per hour for the first two hours 
and Rs. 10 per hour for each additional hour. For Four Wheeler, charge 
Rs. 50 per hour for the first two hours and Rs. 30 per hour for each 
additional hour. Display vehicle details and total parking charge. 
Demonstrate runtime polymorphism using a Parking Charge reference.
*/
interface parkingCharge{
    double calculateCharge();
    void displayDetails();
}
class vehicleParking{
    int vehicleNo;
    String vehicleType;
    float parkingHours;
    vehicleParking(int no, String type, float hours){
        vehicleNo = no;
        vehicleType = type;
        parkingHours = hours;
    }
}
class TwoWheeler extends vehicleParking implements parkingCharge{
    TwoWheeler(int no, String type, float hours){
        super(no, type, hours);
    }
    public double calculateCharge(){
        double charge;
        if(parkingHours <= 2){
            charge = parkingHours * 20;
        }
        else{
            charge = 40 + (parkingHours - 2)*10;
        }
        return charge;
    }
    public void displayDetails(){
        System.out.println("Vehicle Parking Details : ");
        System.out.println("Vehicle Number : " + vehicleNo);
        System.out.println("Vehicle Type : " + vehicleType);
        System.out.println("Parking Hours : " + parkingHours);
        System.out.println("Total Parking Charge : " + this.calculateCharge());
    }
}

class FourWheeler extends vehicleParking implements parkingCharge{
    FourWheeler(int no, String type, float hours){
        super(no, type, hours);
    }
    public double calculateCharge(){
        double charge;
        if(parkingHours <= 2){
            charge = parkingHours * 50;
        }
        else{
            charge = 100 + (parkingHours - 2)*30;
        }
        return charge;
    }
    public void displayDetails(){
        System.out.println("Vehicle Parking Details : ");
        System.out.println("Vehicle Number : " + vehicleNo);
        System.out.println("Vehicle Type : " + vehicleType);
        System.out.println("Parking Hours : " + parkingHours);
        System.out.println("Total Parking Charge : " + this.calculateCharge());
    }
}
public class LabProgram3b {
    public static void main(String[] args) {
        parkingCharge v1;
        v1 = new TwoWheeler(5694, "Two Wheeler", 5);
        v1.displayDetails();
        v1 = new FourWheeler(2847, "Four Wheeler", 4);
        v1.displayDetails();
    }
}
