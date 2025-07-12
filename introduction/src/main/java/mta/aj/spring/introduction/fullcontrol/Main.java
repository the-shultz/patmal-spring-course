package mta.aj.spring.introduction.fullcontrol;

import mta.aj.spring.introduction.fullcontrol.vehicle.Car;
import mta.aj.spring.introduction.fullcontrol.vehicle.CircusBicycle;
import mta.aj.spring.introduction.fullcontrol.vehicle.Vehicle;

public class Main {
    public static void main(String[] args) {

        Vehicle car = new Car();
        CircusBicycle circusBicycle = new CircusBicycle();

        System.out.println("Car: " + car);
        car.drive();
        System.out.println("==============");
        System.out.println("Circus bicycle: " + circusBicycle);
        circusBicycle.drive();
        
    }
}
