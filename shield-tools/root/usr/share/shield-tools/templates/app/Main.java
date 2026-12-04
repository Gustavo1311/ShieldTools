import shield.*;

public class Main extends App {
    int total = Store.get("total", 0);  // what was saved last time

    // draw() runs again by itself after every tap
    protected void draw(Screen s) throws Exception {
        s.title("Total: " + total);
        s.row(() -> {
            s.button("-1", () -> change(total - 1));
            s.button("+1", () -> change(total + 1));
        });
        s.button("Start over", () -> change(0));
    }

    void change(int value) {
        total = value;
        Store.set("total", total);
    }
}
