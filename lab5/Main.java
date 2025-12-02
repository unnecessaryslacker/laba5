public class Main {
    public static void main(String[] args) {

        Train train = new Train();

        train.add(new PassengerCar("P1", 3, 45));
        train.add(new ComfortCar("C1", 1, 30));
        train.add(new LuggageCar("L1", 5, 800));
        train.add(new PassengerCar("P2", 2, 50));

        System.out.println("Original train");
        System.out.println(train);

        System.out.println("Total passengers: " + train.totalPassengers());
        System.out.println("Total luggage: " + train.totalLuggage() + " kg");

        train.sortByComfort();
        System.out.println("\nSorted by comfort");
        System.out.println(train);

        RailCar found = train.findByPassengerRange(40, 60);
        System.out.println("Found in passenger range: " + found);
    }
}
