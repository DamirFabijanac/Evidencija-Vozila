public class Motocikl extends Vozilo {
    String tip;

    public Motocikl(String r, String m, int g, String t) throws NeispravniPodaciException {
        super(r, m, g);
        tip = t;
    }

    public void prikaziPodatke() {
        super.prikaziPodatke();
        System.out.println("Tip: " + tip);
    }

    public String toFileString() {
        return "MOTO," + registracija + "," + marka + "," + godina + "," + tip;
    }
}
