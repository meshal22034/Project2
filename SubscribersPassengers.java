
package org.example;

public class SubscribersPassengers extends Passenger {

    public SubscribersPassengers(String name, String id) {
        super(name, id);
    }

    @Override
    public void reserveCar(Car car) {

        if (car.getMaximumCapacity() == 0) {
            throw new IllegalArgumentException(" CAR IS FULL ");
        }

        setReservedCar(car);

        double price = car.getRoute().getPrice();

        setTripCost(price * 0.5);

        car.setMaximumCapacity(car.getMaximumCapacity() - 1);
    }

    @Override
    public void displayInfo() {
        System.out.println(" Name " + getName());
        System.out.println(" ID " + getId());
        System.out.println(" Trip Cost  " + getTripCost());
    }
}
