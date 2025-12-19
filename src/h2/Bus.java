package h2;

import java.util.ArrayList;

public class Bus {

    public ArrayList<Passenger> passengers;

    public Bus() {
        passengers = new ArrayList<>();
    }

    public void enterBus(Passenger p) {
        passengers.add(p);
    }

    private void exitBus() {
        for (int i = passengers.size() - 1; i >= 0; i--) {
            Passenger p = passengers.get(i);
            if (p.visited == p.planned) {
                passengers.remove(i);
            }
        }
    }

    public void nextStop() {
        for (int i = 0; i < passengers.size(); i++) {
            Passenger p = passengers.get(i);
            p.visited++;
        }
        exitBus();
    }

    public void nextStop(Passenger[] boarding) {
        nextStop(); // visited++ und exitBus()

        for (int i = 0; i < boarding.length; i++) {
            enterBus(boarding[i]);
        }
    }

    public ArrayList<Passenger> findPassengersWithoutTickets() {
        ArrayList<Passenger> removed = new ArrayList<>();

        for (int i = passengers.size() - 1; i >= 0; i--) {
            Passenger p = passengers.get(i);

            if (p.ticket == false) {
                passengers.remove(i);
                removed.add(0, p);
            }
        }

        return removed;
    }

    public void transferPassengers(Bus otherBus, String[] passengerNames) {
        ArrayList<Passenger> toTransfer = new ArrayList<>();

        // 1) sammeln (Reihenfolge bleibt wie im Bus)
        for (int i = 0; i < passengers.size(); i++) {
            Passenger p = passengers.get(i);

            boolean wanted = false;
            for (int j = 0; j < passengerNames.length; j++) {
                if (p.name.equals(passengerNames[j])) {
                    wanted = true;
                    break;
                }
            }

            if (wanted) {
                toTransfer.add(p);
            }
        }

        // 2) aus diesem Bus entfernen
        for (Passenger p : toTransfer) {
            passengers.remove(p); // remove(Object)
        }

        // 3) in anderen Bus einsteigen lassen
        for (Passenger p : toTransfer) {
            otherBus.enterBus(p);
        }
    }
}
