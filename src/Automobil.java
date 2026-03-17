public class Automobil extends Vozilo {

    private int brojVrata;

    public Automobil(String registracija, String marka, int godina, int brojVrata)
            throws NeispravniPodaciException {

        super(registracija, marka, godina);

        if (brojVrata <= 0)
            throw new NeispravniPodaciException("Broj vrata ne može biti negativan!");

        this.brojVrata = brojVrata;
    }

    @Override
    public void prikaziPodatke() {
        super.prikaziPodatke();
        System.out.println("Broj vrata: " + brojVrata);
    }

    public int getBrojVrata() {
        return brojVrata;
    }
}