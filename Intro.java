package OOPS;



// creating a class
class Car{
    String color;  //variable 
    String brand;
    int model;
    void drive(){  // method
        System.out.println(color +" "+ brand + " "+ model + " "+ "car is driveing on the road");
    }
}
public class Intro{
    public static void main(String args[]){
        Car obj = new Car();
        obj.color = "red";
        obj.brand = "volvo";
        obj.model = 2025;

        obj.drive();

        Car obj2 = new Car();
        obj2.color = "black";
        obj2.brand ="BMW";
        obj2.model = 2023;
        obj2.drive();

    }
}