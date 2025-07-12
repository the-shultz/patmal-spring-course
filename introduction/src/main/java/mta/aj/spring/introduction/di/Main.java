package mta.aj.spring.introduction.di;

import mta.aj.spring.introduction.di.api.Vehicle;
import mta.aj.spring.introduction.di.impl.container.Container;

public class Main {

    public static void main(String[] args) {
        Vehicle car = Container.getCar();
        Vehicle circusBicycle = Container.getBicycle();

        System.out.println("Car: " + car);
        car.drive();
        System.out.println("==============");
        System.out.println("Circus bicycle: " + circusBicycle);
        circusBicycle.drive();
    }
}
