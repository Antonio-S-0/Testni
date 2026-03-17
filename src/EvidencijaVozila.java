import java.io.*;
import java.util.ArrayList;

public class EvidencijaVozila {

    private ArrayList<Vozilo> vozila = new ArrayList<>();

    public void dodajVozilo(Vozilo v) {
        vozila.add(v);
    }

    public void prikaziSvaVozila() {
        for (Vozilo v : vozila) {
            v.prikaziPodatke();
            System.out.println("-");
        }
    }

    public void spremiPodatkeUDatoteku(String datoteka) {

        try (PrintWriter pw = new PrintWriter(new FileWriter(datoteka))) {

            for (Vozilo v : vozila) {

                if (v instanceof Automobil a) {
                    pw.println("Automobil;" +
                            a.getRegistracija() + ";" +
                            a.getMarka() + ";" +
                            a.getGodinaProizvodnje() + ";" +
                            a.getBrojVrata());
                }

                if (v instanceof Motocikl m) {
                    pw.println("Motocikl;" +
                            m.getRegistracija() + ";" +
                            m.getMarka() + ";" +
                            m.getGodinaProizvodnje() + ";" +
                            m.getTipMotora());
                }
            }

            System.out.println("Podaci uspješno spremljeni!");

        } catch (IOException e) {
            System.out.println("Greška pri spremanju u datoteku: " + e.getMessage());
        }
    }

    public void ucitajPodatkeIzDatoteke(String datoteka) {

        vozila.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(datoteka))) {

            String red;

            while ((red = br.readLine()) != null) {

                String[] d = red.split(";");

                try {
                    if (d[0].equals("Automobil")) {

                        Automobil a = new Automobil(
                                d[1], d[2],
                                Integer.parseInt(d[3]),
                                Integer.parseInt(d[4])
                        );
                        vozila.add(a);

                    } else if (d[0].equals("Motocikl")) {

                        Motocikl m = new Motocikl(
                                d[1], d[2],
                                Integer.parseInt(d[3]),
                                d[4]
                        );
                        vozila.add(m);
                    }

                } catch (NeispravniPodaciException ex) {
                    System.out.println("Preskočen unos zbog greške: " + ex.getMessage());
                }
            }

            System.out.println("Podaci uspješno učitani!");

        } catch (IOException e) {
            System.out.println("Greška pri čitanju datoteke: " + e.getMessage());
        }
    }
}