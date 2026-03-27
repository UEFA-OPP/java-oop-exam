public class SpaceShip {

    private String ner;
    private int tulsh;
    private int zorchigch;
    private double km;

    public SpaceShip(String ner) {
        this.ner = ner;
        this.tulsh = 100;
        this.zorchigch = 0;
        this.km = 0;
    }

    public String zorchigchAvah(int too) {
        if (zorchigch + too > 10) {
            return "Багтаамж хэтэрлээ!";
        }
        zorchigch += too;
        return too + " зорчигч нэмэгдлээ";
    }

    public String nisleg(double d) {
        int shardlagaTulsh = (int)(d * 0.5);

        if (shardlagaTulsh > tulsh) {
            return "Түлш дутуу!";
        }

        tulsh -= shardlagaTulsh;
        km += d;
        return d + " км Нислэг амжилттай! Үлдсэн түлш: " + tulsh + "%";
    }

    public String tulshTsenegleh(int hemjee) {
        if (tulsh + hemjee > 100) {
            tulsh = 100;
            return "Түлшний сав дүүрлээ!";
        }
        tulsh += hemjee;
        return hemjee + "% түлш цэнэглэгдлээ. Одоогийн түлш: " + tulsh + "%";
    }

    @Override
    public String toString() {
        return "🚀 " + ner + " | Түлш: " + tulsh + "% | Зорчигч: " + zorchigch + " | Нийт: " + km + " км";
    }
}
