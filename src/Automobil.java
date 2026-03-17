public class Automobil extends Vozilo {
    int vrata;

    public Automobil(String r, String m, int g, int v) throws NeispravniPodaciException {
        super(r, m, g);
        vrata = v;
    }

    public void prikaziPodatke() {
        super.prikaziPodatke();
        System.out.println("Vrata: " + vrata);
    }

    public String toFileString() {
        return "AUTO," + registracija + "," + marka + "," + godina + "," + vrata;
    }
}
