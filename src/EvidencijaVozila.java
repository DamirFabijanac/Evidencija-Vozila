import java.io.*;
import java.util.*;

public class EvidencijaVozila {
    List<Vozilo> lista = new ArrayList<>();

    public void dodaj(Vozilo v) {
        lista.add(v);
    }

    public void spremi(String f) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(f))) {
            for (Vozilo v : lista) pw.println(v.toFileString());
        } catch (Exception e) {}
    }

    public void ucitaj(String f) {
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String l;
            while ((l = br.readLine()) != null) {
                String[] d = l.split(",");
                if (d[0].equals("AUTO"))
                    dodaj(new Automobil(d[1], d[2], Integer.parseInt(d[3]), Integer.parseInt(d[4])));
                else
                    dodaj(new Motocikl(d[1], d[2], Integer.parseInt(d[3]), d[4]));
            }
        } catch (Exception e) {}
    }

    public void ispisi() {
        for (Vozilo v : lista) {
            v.prikaziPodatke();
            System.out.println("---");
        }
    }
}
