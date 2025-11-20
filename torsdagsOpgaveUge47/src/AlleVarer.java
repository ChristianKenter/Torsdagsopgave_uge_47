import java.io.File;
import java.util.*;

public class AlleVarer {

    ArrayList<TilbudsVarer> alleVarer = new ArrayList<>();
    double price, quantity;
    String name, priceDate, unit, id;
    boolean isBudgetBrand, isWeighted, isBio, isAvailable;

    AlleVarer() {}

    AlleVarer(String id, String name, String priceDate, double price, boolean isBudgetBrand, double quantity, String unit, boolean isWeighted, boolean isBio, boolean isAvailable) {
        this.id = id;
        this.name = name;
        this.priceDate = priceDate;
        this.price = price;
        this.isBudgetBrand = isBudgetBrand;
        this.quantity = quantity;
        this.unit = unit;
        this.isWeighted = isWeighted;
        this.isBio = isBio;
        this.isAvailable = isAvailable;
    }

    public void addToAlleVarer() {
        try (Scanner scan = new Scanner(new File("src/Files/varer.csv"))) {
            while (scan.hasNextLine()) {
                String[] tekstUdsnit = scan.nextLine().split(";");
                alleVarer.add(new TilbudsVarer(
                        tekstUdsnit[0],
                        tekstUdsnit[1],
                        tekstUdsnit[2],
                        Double.parseDouble(tekstUdsnit[3]),
                        Boolean.parseBoolean(tekstUdsnit[4]),
                        Double.parseDouble(tekstUdsnit[5]),
                        tekstUdsnit[6],
                        Boolean.parseBoolean(tekstUdsnit[7]),
                        Boolean.parseBoolean(tekstUdsnit[8]),
                        Boolean.parseBoolean(tekstUdsnit[9]))
                );
            }

        } catch (Exception e) {
            System.out.println("File 'alleVarer' not found");
        }
    }

    public String toString(){
        return id + name + priceDate + price + isBudgetBrand + quantity + unit + isWeighted + isBio + isAvailable;
    }
}

//      id;                name;                             priceDate;      price;    isBudgetBrand;    quantity;   unit;    isWeighted;      isBio;    isAvailable
//8000500279823;    Kinder Kalender Hus, 234 GR / Polen;    2023-11-08;      110.0;         false;         234;       g;         false;        false;      true
//     int                String                               String        double          boolean         int      String       boolean       boolean    boolean