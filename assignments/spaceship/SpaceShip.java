public class SpaceShip {

    // 1. Private талбаруудыг зарлах
    private String ner;
    private int tulsh;
    private int zorchigch;
    private double km;

    // 2. Constructor: Зөвхөн нэрийг авч, бусад утгыг анхны утгаар нь онооно
    public SpaceShip(String ner) {
        this.ner = ner;
        this.tulsh = 100;    // Анхны утга 100
        this.zorchigch = 0;  // Анхны утга 0
        this.km = 0.0;       // Анхны утга 0.0
    }

    // 3. Зорчигч авах метод
    public String zorchigchAvah(int too) {
        if (this.zorchigch + too > 10) {
            return "Багтаамж хэтэрлээ!";
        } else {
            this.zorchigch += too;
            return too + " зорчигч нэмэгдлээ";
        }
    }

    // 4. Нислэг хийх метод
    public String nisleg(double zai) {
        double zartsuulalt = zai * 0.5;
        if (this.tulsh < zartsuulalt) {
            return "Түлш дутуу!";
        } else {
            this.tulsh -= zartsuulalt; // Түлш хасагдана
            this.km += zai;           // Нийт явсан зам нэмэгдэнэ
            return "Нислэг амжилттай! " + zai + " км нисэв";
        }
    }

    // 5. Түлш цэнэглэх метод
    public void tulshTsenegleh(int hemjee) {
        // Math.min ашиглан 100-аас хэтрүүлэхгүйгээр нэмэх
        this.tulsh = Math.min(100, this.tulsh + hemjee);
    }

    // 6. toString() метод - Мэдээллийг форматлаж харуулах
    @Override
    public String toString() {
        return "🚀 " + ner + " | Түлш: " + tulsh + "% | Зорчигч: " + zorchigch + " | Нийт: " + km + " км";
    }
}