
package org.example;

public class NonSubscribersPassengers extends Passenger {

    private boolean discountCoupon;

    public NonSubscribersPassengers(String name, String id, boolean discountCoupon) {
        super(name, id);
        this.discountCoupon = discountCoupon;
    }

    public boolean isDiscountCoupon() {
        return discountCoupon;
    }

    public void setDiscountCoupon(boolean discountCoupon) {
        this.discountCoupon = discountCoupon;
    }

    @Override
    public void reserveCar(Car car) {

        if (car.getMaximumCapacity() == 0) {
            throw new IllegalArgumentException(" CAR IS FULL ");
        }

        setReservedCar(car);

        if (discountCoupon == true) {
            setTripCost(car.getRoute().getPrice() - (car.getRoute().getPrice() * 0.1));
        } else {
            setTripCost(car.getRoute().getPrice());
        }

        car.setMaximumCapacity(car.getMaximumCapacity() - 1);
    }

    @Override
    public void displayInfo() {
        System.out.println(" Name " + getName());
        System.out.println(" ID " + getId());
        System.out.println(" Discount Coupon " + discountCoupon);
        System.out.println(" Trip Cost " + getTripCost());
    }
}
