import java.util.ArrayList;

public class FoodStation {

    private String ner;
    private ArrayList<String> menu;
    private ArrayList<Integer> uneNuud;
    private int niitOrlogo;

    public FoodStation(String ner) {
        this.ner = ner;
        menu = new ArrayList<>();
        uneNuud = new ArrayList<>();
        niitOrlogo = 0;
    }

    public void tsesNemeh(String hool, int une) {
        menu.add(hool);
        uneNuud.add(une);
    }

    public String zahialga(String hool) {
        int idx = menu.indexOf(hool);
        if (idx == -1) return "❌ Цэсэнд байхгүй";
        niitOrlogo += uneNuud.get(idx);
        return "✅ " + hool + " бэлтгэж байна";
    }

    public String hamgiinHvnstei() {
        if (menu.isEmpty()) return "Цэс хоосон";
        int maxIdx = 0;
        for (int i = 1; i < uneNuud.size(); i++) {
            if (uneNuud.get(i) > uneNuud.get(maxIdx)) maxIdx = i;
        }
        return menu.get(maxIdx);
    }

    public String toString() {
        return "🍜 " + ner + " | Цэс: " + menu.size() + " хоол | Орлого: " + niitOrlogo + "₮";
    }
}