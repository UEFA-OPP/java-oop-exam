import java.util.ArrayList;

public class CommSystem {

    // 1. Private талбарууд (Encapsulation)
    private String stationNer;
    private ArrayList<String> log;
    private int signalHvch = 100;
    private boolean offline = false;

    // 2. Constructor
    public CommSystem(String stationNer) {
        this.stationNer = stationNer;
        this.log = new ArrayList<>();
    }

    // 3. Мессеж илгээх
    public String ilgeeh(String hvleenAvagch, String mesg) {
        if (this.offline) {
            return "📡 Офлайн!";
        }
        
        this.signalHvch -= 5;
        if (this.signalHvch < 10) {
            this.offline = true;
        }
        
        log.add("→ " + hvleenAvagch + ": " + mesg);
        return "Илгээлээ: " + hvleenAvagch;
    }

    // 4. Мессеж хүлээн авах
    public void hvleenAvah(String ilgeegch, String mesg) {
        log.add("← " + ilgeegch + ": " + mesg);
    }

    // 5. Сигнал сэргээх
    public void signalSergemjuuleh() {
        this.signalHvch = 100;
        this.offline = false;
    }

    // 6. Сүүлийн N логийг харах (StringBuilder ашиглах)
    public String logHarah(int n) {
        StringBuilder sb = new StringBuilder();
        int size = log.size();
        
        // Хэрэв n жагсаалтаас их бол бүгдийг нь харуулна
        int start = Math.max(0, size - n);
        
        for (int i = start; i < size; i++) {
            sb.append(log.get(i)).append("\n");
        }
        
        return sb.toString().trim(); // Сүүлийн илүүдэл \n-ийг арилгав
    }

    // 7. toString() - Станцын төлөв байдал
    @Override
    public String toString() {
        String status = offline ? "OFFLINE" : "ONLINE";
        return "📡 " + stationNer + " [" + status + "] Signal: " + signalHvch + "% | Лог: " + log.size() + " мессеж";
    }
}