import java.util.ArrayList;

public class FoodStation {
    // Private fields
    private String ner;
    private ArrayList<String> menu;
    private ArrayList<Integer> uneNuud;
    private int niitOrlogo;

    // Constructor
    public FoodStation(String ner) {
        this.ner = ner;
        this.menu = new ArrayList<>();
        this.uneNuud = new ArrayList<>();
        this.niitOrlogo = 0;
    }

    // 1. Цэсэнд хоол нэмэх
    public void tsesNemeh(String hool, int une) {
        menu.add(hool);
        uneNuud.add(une);
    }

    // 2. Хоол захиалах
    public String zahialga(String hool) {
        int index = menu.indexOf(hool);
        if (index == -1) {
            return "❌ Цэсэнд байхгүй";
        } else {
            niitOrlogo += uneNuud.get(index);
            return "✅ " + hool + " бэлтгэж байна";
        }
    }

    // 3. Хамгийн үнэтэй хоол
    public String hamgiinHvnstei() {
        if (menu.isEmpty()) {
            return "Цэс хоосон";
        }

        int maxUne = uneNuud.get(0);
        int maxIndex = 0;
        for (int i = 1; i < uneNuud.size(); i++) {
            if (uneNuud.get(i) > maxUne) {
                maxUne = uneNuud.get(i);
                maxIndex = i;
            }
        }
        return menu.get(maxIndex);
    }

    // 4. toString
    @Override
    public String toString() {
        return "🍜 " + ner + " | Цэс: " + menu.size() + " хоол | Орлого: " + niitOrlogo + "₮";
    }
}