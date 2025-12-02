public abstract class RailCar {
    protected String id;
    protected int comfortLevel;

    public RailCar(String id, int comfortLevel) {
        this.id = id;
        this.comfortLevel = comfortLevel;
    }

    public int getComfortLevel() { return comfortLevel; }
    public String getId() { return id; }

    public abstract int getPassengers();
    public abstract int getLuggageWeight();

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id=" + id + ", comfort=" + comfortLevel + "}";
    }
}
