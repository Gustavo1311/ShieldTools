import shield.*;
import java.util.*;

public class Main extends App {
    List<String> tasks = new ArrayList<>();
    String typed = "";

    public void start() {
        for (String t : Shield.load("tasks", "").split("\n")) if (!t.isEmpty()) tasks.add(t);
    }

    public void screen() {
        input("New task", typed, s -> typed = s);
        button("Add", () -> {
            if (typed.isBlank()) return;
            tasks.add(typed);
            typed = "";
            save();
        });
        for (String t : tasks) item(t, () -> {
            tasks.remove(t);  // tap a task to finish it
            message("Done: " + t);
            save();
        });
    }

    void save() { Shield.save("tasks", String.join("\n", tasks)); }
}
