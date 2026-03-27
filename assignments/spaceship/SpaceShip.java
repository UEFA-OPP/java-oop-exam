public class SpaceShip {

    // 1. Private талбарууд (Encapsulation)
    private String ner;
    private int tulsh = 100;
    private int zorchigch = 0;
    private double km = 0.0;

    // 2. Constructor
    public SpaceShip(String ner) {
        this.ner = ner;
    }

    // 3. Зорчигч авах функц
    public String zorchigchAvah(int too) {
        if (this.zorchigch + too > 10) {
            return "Багтаамж хэтэрлээ!";
        }
        this.zorchigch += too;
        return too + " зорчигч нэмэгдлээ";
    }

    // 4. Нислэг хийх функц
    public String nisleg(double zai) {
        double zartsulalt = zai * 0.5;
        
        if (this.tulsh < zartsulalt) {
            return "Түлш дутуу!";
        }
        
        this.tulsh -= (int) zartsulalt;
        this.km += zai;
        return "Нислэг амжилттай! " + zai + " км нисэв";
    }

    // 5. Түлш цэнэглэх (Math.min ашиглах)
    public void tulshTsenegleh(int hemjee) {
        this.tulsh = Math.min(100, this.tulsh + hemjee);
    }

    // 6. toString() - Хөлгийн мэдээлэл харуулах
    @Override
    public String toString() {
        return "🚀 " + ner + " | Түлш: " + tulsh + "% | Зорчигч: " + zorchigch + " | Нийт: " + km + " км";
    }
}
