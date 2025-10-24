package lab8part3;

public class Car extends RoadVehicle implements Refuelable{

    @Override
    public void indicate(String direction) {
        //code to indicate in car
    }

    @Override
    public void park() {
        //code to park car
    }

    @Override
    public void travel(String destination) {
        //code to travel by car
    }

    @Override
    public void refuel(String fuel) {
        //code to refuel car
    }

    @Override
    public void checkFuel() {
        //return fuel percentage
    }

    @Override
    public void getFuelType() {
        //return fuel type
    }

    public void changeGear(){
        //code to change gear
    }
}
