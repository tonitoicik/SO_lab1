import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

public class TimerDemo {
    private static JTextArea outputArea;
    private static Timer afterDelayTimer, atTimeTimer, periodicTimer, stopper;

    private static String ts() {
        return new SimpleDateFormat("HH:mm:ss").format(new Date());
    }

    private static void log(String msg) {
        SwingUtilities.invokeLater(() -> {
            outputArea.append(ts() + " " + msg + "\n");
        });
    }

    static class BeepTask extends TimerTask {
        @Override
        public void run() {
            Toolkit.getDefaultToolkit().beep();
            log("Звук воспроизведён");
        }
    }

    static class PrintTask extends TimerTask {
        private final String msg;
        public PrintTask(String msg) { this.msg = msg; }
        @Override
        public void run() { log(msg); }
    }

    private static void startTimers() {
        log("Start");

        afterDelayTimer = new Timer("afterDelayTimer");
        long delayMs = 5_000;
        afterDelayTimer.schedule(new PrintTask("Прошло 5 секунд с запуска"), delayMs);

        atTimeTimer = new Timer("atTimeTimer");
        Date at = new Date(System.currentTimeMillis() + 10_000);
        atTimeTimer.schedule(new PrintTask("Сообщение по расписанию (через 10 секунд от старта)"), at);

        periodicTimer = new Timer("periodicTimer");
        long periodMs = 2_000;
        periodicTimer.scheduleAtFixedRate(new BeepTask(), 0, periodMs);

        stopper = new Timer("stopper");
        stopper.schedule(new TimerTask() {
            @Override
            public void run() {
                log("Останавливаю периодический таймер");
                periodicTimer.cancel();
                periodicTimer.purge();
                afterDelayTimer.cancel();
                atTimeTimer.cancel();
                log("Готово");
            }
        }, 12_000);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Timer Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 300);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        JButton startButton = new JButton("Start");
        startButton.addActionListener(e -> startTimers());

        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(startButton, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
