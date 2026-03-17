public class Vozilo {
    protected String registracija, marka;
    protected int godina;

    public Vozilo(String r, String m, int g) throws NeispravniPodaciException {
        if (g < 0) throw new NeispravniPodaciException("Greška godina");
        registracija = r;
        marka = m;
        godina = g;
    }

    public void prikaziPodatke() {
        System.out.println(registracija + " " + marka + " " + godina);
    }

    public String toFileString() {
        return "VOZILO," + registracija + "," + marka + "," + godina;
    }
}
