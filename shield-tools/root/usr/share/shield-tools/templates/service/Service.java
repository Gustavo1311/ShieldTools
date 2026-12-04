import shield.*;

/** Works with the window closed, while Shield App is open. */
public class Service {
    public static void main(String[] args) throws Exception {
        for (int i = 1; ; i++) {
            Files.write("count", String.valueOf(i));
            if (i % 30 == 0) Phone.notice("working for " + i + " minutes");
            Thread.sleep(60000);
        }
    }
}
