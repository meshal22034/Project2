package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Route route1 = new Route(" Riyadh ", " ALBAHA ", 200);
        Route route2 = new Route(" Riyadh ", " MAKKAH ", 300);
        Car car1 = new Car(" C101 ", route1, 0);
        Car car2 = new Car(" C102 ", route2, 3);
        Passenger[] passengers = new Passenger[2];
        passengers[0] = new SubscribersPassengers(" MESHAL ", " Pas001 ");
        passengers[1] = new NonSubscribersPassengers(" ALI ", " Pas002 ", true);
        try {
            passengers[0].reserveCar(car1);
        } catch (IllegalArgumentException e) {
            System.out.println("******************");
            System.out.println(" Reservation Error " + e.getMessage());
        }
        try {
            passengers[1].reserveCar(car2);
        } catch (IllegalArgumentException e) {
            System.out.println(" Reservation Error " + e.getMessage());
        }
        for (int i = 0; i < passengers.length; i++) {
            passengers[i].displayInfo();
            System.out.println("******************");
        }

    }
}




