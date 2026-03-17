public class Main {
    public static void main(String[] args) {

        try {
            EvidencijaVozila evidencija = new EvidencijaVozila();

            Automobil a1 = new Automobil("OS123AA", "Audi", 2018, 5);
            Motocikl m1 = new Motocikl("ZG456BB", "Yamaha", 2020, "Sportski");

            evidencija.dodajVozilo(a1);
            evidencija.dodajVozilo(m1);

            System.out.println("---- Ispis vozila ----");
            evidencija.prikaziSvaVozila();

            evidencija.spremiPodatkeUDatoteku("vozila.txt");

            EvidencijaVozila nova = new EvidencijaVozila();
            nova.ucitajPodatkeIzDatoteke("vozila.txt");

            System.out.println("Učitana vozila");
            nova.prikaziSvaVozila();

        } catch (NeispravniPodaciException e) {
            System.out.println("Greška: " + e.getMessage());
        }
    }
}