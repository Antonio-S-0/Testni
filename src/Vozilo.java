public class Vozilo {

    private String registracija;
    private String marka;
    private int godinaProizvodnje;

    public Vozilo(String registracija, String marka, int godinaProizvodnje)
            throws NeispravniPodaciException {

        if (godinaProizvodnje <= 0)
            throw new NeispravniPodaciException("Godina proizvodnje ne može biti negativna!");

        this.registracija = registracija;
        this.marka = marka;
        this.godinaProizvodnje = godinaProizvodnje;
    }

    public void prikaziPodatke() {
        System.out.println("Registracija: " + registracija);
        System.out.println("Marka: " + marka);
        System.out.println("Godina proizvodnje: " + godinaProizvodnje);
    }

    public String getRegistracija() {
        return registracija;
    }

    public String getMarka() {
        return marka;
    }

    public int getGodinaProizvodnje() {
        return godinaProizvodnje;
    }
}