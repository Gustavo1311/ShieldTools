import shield.*;

public class Main extends App {
    protected void start() {
        every(1000, () -> {});  // only draws again
    }

    protected void draw(Screen s) {
        s.title(Files.exists("count") ? "Minutes: " + Files.read("count") : "The service did not start yet");
        s.text("Turn on \"Work with the window closed\" in Programs.");
    }
}
