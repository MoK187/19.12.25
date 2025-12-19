package h1;

import java.util.ArrayList;

public class PrioListe {

    public ArrayList<Patient> myList = new ArrayList<>();

    public void addPatient(Patient p) {

        //  Wenn Liste leer -> vorne rein und Methode beenden
        //  for-Schleife i von 0 bis size-1
        //  wenn p.prio kleiner ist als myList.get(i).prio:   -> an Index i einfügen und Methode beenden
        //  Wenn nirgendwo eingefügt -> ans Ende
    }

    public Patient getNextPatient() {
        // erstes Element zurückgeben UND entfernen
        return null;
    }

    public int getPosition(Patient p) {
        //Index von p liefern, sonst -1 (Vergleich mit ==)
        return -1;
    }
}
