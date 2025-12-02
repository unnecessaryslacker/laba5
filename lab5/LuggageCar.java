public class LuggageCar extends RailCar {

    private int luggageWeight;

    public LuggageCar(String id, int comfortLevel, int luggageWeight) {
        super(id, comfortLevel);
        this.luggageWeight = luggageWeight;
    }

    @Override
    public int getPassengers() { return 0; }

    @Override
    public int getLuggageWeight() { return luggageWeight; }

    @Override
    public String toString() {
        return super.toString() + ", luggage=" + luggageWeight + "kg}";
    }
}
