/*
 Develop a Java program to create an abstract class Energy Source with 
 members Source ID, Source Name, and Energy Generated (in kWh). 
 Include an abstract method calculate Efficiency(). Derive the classes Solar Energy 
 and Wind Energy from Energy Source and implement the method based on the following criteria: 
 For Solar Energy, efficiency is calculated as (Energy Generated / 5000) × 100. For Wind Energy, 
 efficiency is calculated as (Energy Generated / 8000) × 100. 
 Display source details and efficiency percentage. Demonstrate dynamic method dispatch using 
 an Energy Source reference.
*/

abstract class EnergySource {
    int srcID;
    String srcName;
    double Energy;
    EnergySource(int id, String name, double energy){
        srcID = id;
        srcName = name;
        Energy = energy;
    }
    abstract double calculateEfficiency();
    void display(){
        System.out.println("*** Source Details ***");
        System.out.println("Source ID : " + srcID);
        System.out.println("Source Name : " + srcName);
        System.out.println("Energy Generated : " + Energy + " kWh");
        System.out.println("Energy efficiency : " + this.calculateEfficiency() + " %");
        System.out.println();
    }
}
class SolarEnergy extends EnergySource{
    SolarEnergy(int id, String name, double energy){
        super(id, name, energy);
    }
    @Override 
    double calculateEfficiency(){
        double efficiency = (Energy/5000)*100;
        return efficiency;
    }
}

class WindEnergy extends EnergySource{
    WindEnergy(int id, String name, double energy){
        super(id, name, energy);
    }
    @Override 
    double calculateEfficiency(){
        double efficiency = (Energy/8000)*100;
        return efficiency;
    }
}

public class LabProgram3a {
    public static void main(String[] args) {
        EnergySource e1;
        e1 = new SolarEnergy(456, "Sun", 4780);
        e1.display();
        e1 = new WindEnergy(328, "Wind", 6500);
        e1.display();
    }
}
