package h2;

public class H2_main {

    public static void main(String[] args) {

        Bus bus1 = new Bus();
        Bus bus2 = new Bus();

        // Einsteigen
        bus1.enterBus(new Passenger("Ali", 1, true));    // steigt nach 1 Stop aus
        bus1.enterBus(new Passenger("Omar", 3, false));  // hat kein Ticket
        bus1.enterBus(new Passenger("Sara", 2, true));

        // 1 Stop 
        bus1.nextStop();
        System.out.println("Nach 1 Stop (bus1):");
        for (Passenger p : bus1.passengers) {
            System.out.println(p.name + " visited=" + p.visited + " planned=" + p.planned + " ticket=" + p.ticket);
        }

        // Schwarzfahrer raus
        System.out.println("Ohne Ticket entfernt:");
        for (Passenger p : bus1.findPassengersWithoutTickets()) {
            System.out.println(p.name);
        }

        // Neue steigen ein
        Passenger[] boarding = {
            new Passenger("Mona", 1, true),
            new Passenger("Hassan", 2, true)
        };
        bus1.nextStop(boarding);

        // Transfer zu bus2
        String[] names = { "Sara", "Hassan" };
        bus1.transferPassengers(bus2, names);

        System.out.println("bus1:");
        for (Passenger p : bus1.passengers) System.out.println(p.name);

        System.out.println("bus2:");
        for (Passenger p : bus2.passengers) System.out.println(p.name);
    }
}
