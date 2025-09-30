import java.text.SimpleDateFormat;
import java.util.Date;

public class TimerDemo {
    private static String ts() {
        return new SimpleDateFormat("HH:mm:ss").format(new Date());
    }

    public static void main(String[] args) {
        System.out.println(ts() + " Start");
    }
}
