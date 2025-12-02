public class PassengerCar extends RailCar {

    private int passengers;

    public PassengerCar(String id, int comfortLevel, int passengers) {
        super(id, comfortLevel);
        this.passengers = passengers;
    }

    @Override
    public int getPassengers() { return passengers; }

    @Override
    public int getLuggageWeight() { return 0; }

    @Override
    public String toString() {
        return super.toString() + ", passengers=" + passengers + "}";
    }
}
