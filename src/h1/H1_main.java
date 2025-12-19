package h1;

public class H1_main {

    public static void main(String[] args) {
        PrioListe liste = new PrioListe();

        liste.addPatient(new Patient("A", 1));
        liste.addPatient(new Patient("B", 10));
        liste.addPatient(new Patient("C", 5));
        
        // Ausgabe
        for (Patient p : liste.myList) {
            System.out.println(p.name + " " + p.prio);
        }
    }
}
