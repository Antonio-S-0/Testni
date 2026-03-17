public class Motocikl extends Vozilo {

    private String tipMotora;

    public Motocikl(String registracija, String marka, int godina, String tipMotora)
            throws NeispravniPodaciException {

        super(registracija, marka, godina);

        if (tipMotora == null || tipMotora.isEmpty())
            throw new NeispravniPodaciException("Tip motora ne može biti prazan!");

        this.tipMotora = tipMotora;
    }

    @Override
    public void prikaziPodatke() {
        super.prikaziPodatke();
        System.out.println("Tip motora: " + tipMotora);
    }

    public String getTipMotora() {
        return tipMotora;
    }
}