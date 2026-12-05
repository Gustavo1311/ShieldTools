import shield.*;

public class Main extends App {
    int total = Shield.load("total", 0);  // kept after closing

    public void screen() {
        title("Total: " + total);
        row(() -> {
            button("-1", () -> change(-1));
            button("+1", () -> change(1));
        });
    }

    void change(int n) {
        total += n;
        Shield.save("total", total);
    }
}
