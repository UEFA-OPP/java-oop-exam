import java.util.ArrayList;

public class FoodStation {

    // 1. Private талбарууд (Encapsulation)
    private String ner;
    private ArrayList<String> menu;
    private ArrayList<Integer> uneNuud;
    private int niitOrlogo = 0;

    // 2. Constructor - Жагсаалтуудаа заавал эхлүүлж (initialize) өгнө
    public FoodStation(String ner) {
        this.ner = ner;
        this.menu = new ArrayList<>();
        this.uneNuud = new ArrayList<>();
    }

    // 3. Цэс нэмэх
    public void tsesNemeh(String hool, int une) {
        menu.add(hool);
        uneNuud.add(une);
    }

    // 4. Захиалга авах
    public String zahialga(String hool) {
        int index = menu.indexOf(hool);
        
        if (index == -1) {
            return "❌ Цэсэнд байхгүй";
        }
        
        int une = uneNuud.get(index);
        this.niitOrlogo += une;
        return "✅ " + hool + " бэлтгэж байна";
    }

    // 5. Хамгийн үнэтэй хоол олох
    public String hamgiinHvnstei() {
        if (menu.isEmpty()) {
            return "Цэс хоосон";
        }
        
        int maxIndex = 0;
        for (int i = 1; i < uneNuud.size(); i++) {
            if (uneNuud.get(i) > uneNuud.get(maxIndex)) {
                maxIndex = i;
            }
        }
        return menu.get(maxIndex);
    }

    // 6. toString() - Станцын мэдээлэл
    @Override
    public String toString() {
        return "🍜 " + ner + " | Цэс: " + menu.size() + " хоол | Орлого: " + niitOrlogo + "₮";
    }
}