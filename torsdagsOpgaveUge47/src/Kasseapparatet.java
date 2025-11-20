public class Kasseapparatet {

    AlleVarer varer = new AlleVarer();
    TilbudsVarer tilbud = new TilbudsVarer();
    double tilbudspris;
    double normalpris;
    String vareNavn;
    double total;

    //9694
    public void beregn(int a, int b, int c, int d, int e) {
        System.out.println("Kvittering:");
        sammenlign(a);
        sammenlign(b);
        sammenlign(c);
        sammenlign(d);
        sammenlign(e);
        System.out.println("\nTotal: " + total);
    }

    //Undersøge om varen er på tilbud eller ej, og tage den rigtige pris.
    public void sammenlign(int vareLinje) {
        varer.addToAlleVarer();
        tilbud.addToTilbudsVarer();

        for (int i = 0; i <= tilbud.tilbudsVarer.size() - 1; i++) {
            if (i <= 0) {
                normalpris = varer.alleVarer.get(vareLinje).price;
                vareNavn = varer.alleVarer.get(vareLinje).name;
                System.out.println("Pris: " + "\u001B[32m" + normalpris + "\u001B[37m " + vareNavn + "\u001B[0m");
                total = total + normalpris;
            }

            if (tilbud.tilbudsVarer.get(i).id.equals(varer.alleVarer.get(vareLinje).id)) {
                tilbudspris = varer.alleVarer.get(vareLinje).price - tilbud.tilbudsVarer.get(i).price;
                vareNavn = varer.alleVarer.get(vareLinje).name;
                System.out.println("Rabat: " + "\u001B[31m-" + tilbudspris + "\u001B[37m " + vareNavn + "\u001B[0m");
                total = total - tilbudspris;
                break;
            }
        }
    }
}





