import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

public class TimerDemo {
    private static String ts() {
        return new SimpleDateFormat("HH:mm:ss").format(new Date());
    }

    static class PrintTask extends TimerTask {
        private final String msg;
        public PrintTask(String msg) { this.msg = msg; }
        @Override
        public void run() { System.out.println(ts() + " " + msg); }
    }

    public static void main(String[] args) {
        System.out.println(ts() + " Start");

        Timer afterDelayTimer = new Timer("afterDelayTimer");
        long delayMs = 5_000;
        afterDelayTimer.schedule(new PrintTask("Прошло 5 секунд с запуска"), delayMs);

        Timer atTimeTimer = new Timer("atTimeTimer");
        Date at = new Date(System.currentTimeMillis() + 10_000);
        atTimeTimer.schedule(new PrintTask("Сообщение по расписанию (через 10 секунд от старта)"), at);
    }
}
