import java.util.ArrayList;

public class CommSystem {

    // private талбарууд
    private String stationNer;
    private ArrayList<String> log;
    private int signalHvch = 100;
    private boolean offline = false;

    // Constructor
    public CommSystem(String stationNer) {
        this.stationNer = stationNer;
        this.log = new ArrayList<>();
    }

    // Мессеж илгээх
    public String ilgeeh(String hvleenAvagch, String mesg) {
        if (offline) {
            return "📡 Офлайн!";
        }

        signalHvch -= 5;

        if (signalHvch < 10) {
            offline = true;
        }

        log.add("→ " + hvleenAvagch + ": " + mesg);

        return "Илгээлээ: " + hvleenAvagch;
    }

    // Мессеж хүлээн авах
    public void hvleenAvah(String ilgeegch, String mesg) {
        log.add("← " + ilgeegch + ": " + mesg);
    }

    // Сигнал сэргээх
    public void signalSergemjuuleh() {
        signalHvch = 100;
        offline = false;
    }

    // Лог харах
    public String logHarah(int n) {
        StringBuilder sb = new StringBuilder();

        int start = Math.max(0, log.size() - n);

        for (int i = start; i < log.size(); i++) {
            sb.append(log.get(i)).append("\n");
        }

        return sb.toString();
    }

    // toString
    @Override
    public String toString() {
        String status = offline ? "OFFLINE" : "ONLINE";
        return "📡 " + stationNer + " [" + status + "] Signal: " + signalHvch + "% | Лог: " + log.size() + " мессеж";
    }
}