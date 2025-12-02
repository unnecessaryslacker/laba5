import java.util.*;

public class Train {

    private List<RailCar> cars = new ArrayList<>();

    public void add(RailCar car) {
        cars.add(car);
    }

    public int totalPassengers() {
        return cars.stream().mapToInt(RailCar::getPassengers).sum();
    }

    public int totalLuggage() {
        return cars.stream().mapToInt(RailCar::getLuggageWeight).sum();
    }

    public void sortByComfort() {
        cars.sort(Comparator.comparingInt(RailCar::getComfortLevel));
    }

    public RailCar findByPassengerRange(int min, int max) {
        for (RailCar c : cars) {
            int p = c.getPassengers();
            if (p >= min && p <= max) return c;
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Train: ");
        for (RailCar c : cars) sb.append("  ").append(c).append(" ");
        return sb.toString();
    }
}
