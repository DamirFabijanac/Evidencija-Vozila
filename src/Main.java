import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EvidencijaVozila e = new EvidencijaVozila();

        System.out.print("Koliko vozila: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("AUTO ili MOTO: ");
            String tip = sc.nextLine();

            try {
                System.out.print("Registracija: ");
                String r = sc.nextLine();

                System.out.print("Marka: ");
                String m = sc.nextLine();

                System.out.print("Godina: ");
                int g = sc.nextInt();
                sc.nextLine();

                if (tip.equals("AUTO")) {
                    System.out.print("Vrata: ");
                    int v = sc.nextInt();
                    sc.nextLine();
                    e.dodaj(new Automobil(r, m, g, v));
                } else {
                    System.out.print("Tip motora: ");
                    String t = sc.nextLine();
                    e.dodaj(new Motocikl(r, m, g, t));
                }

            } catch (Exception ex) {
                System.out.println("Greška");
                i--;
            }
        }

        e.spremi("vozila.txt");

        EvidencijaVozila e2 = new EvidencijaVozila();
        e2.ucitaj("vozila.txt");
        e2.ispisi();
    }
}
