public class ComfortCar extends PassengerCar {

    public ComfortCar(String id, int comfortLevel, int passengers) {
        super(id, comfortLevel, passengers);
    }

    @Override
    public String toString() {
        return super.toString() + " (comfort car)}";
    }
}
