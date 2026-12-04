# Shield Tools

Tools to create programs in Java for **Shield OS**, the operating system that runs inside [Shield App](https://github.com/Gustavo1311/ShieldApp).

This repository only has the source code: the `shield` command and the project templates. The packages are built, signed and published by the [ShieldApp repository](https://github.com/Gustavo1311/ShieldApp), which includes this one as a git submodule and has the compiler in `packages/java`.

## Use

In the Shield OS Terminal:

```bash
spi install shield-tools      # downloads the tools, and Java with them
shield new counter            # creates a project: app, game, Terminal command or service
cd counter
edit src/Main.java            # write the code
shield build                  # compiles and creates the .spi
shield build --run            # compiles and opens it to test
shield build --install        # compiles and installs it
```

Everything is written in Java and compiled inside the phone:

```java
import shield.*;

public class Main extends App {
    int total = Store.get("total", 0);

    protected void draw(Screen s) {
        s.title("Total: " + total);
        s.button("Add", () -> Store.set("total", ++total));
    }
}
```

The `shield` library also has text fields, lists, several screens, drawing with touch, files, internet, sensors, location and notices. `man shield` and `man java` explain all of it, with examples.

When something is wrong, the compiler shows every mistake, where it is and how to fix it:

```
Error in src/Main.java, line 8, column 45

  8 | s.button("Add", () -> Store.set("total", ++totl));
    |                                            ^^^^

totl cannot be resolved to a variable.
How to fix: Check the capital letters. To create it: int name = 0;
```

Programs run in an isolated Android process, without files, internet or permissions. They only reach what the Shield OS kernel answers: their own data, and what the person allowed in Programs. Android classes, `java.io.File` and `Socket` do not work. To use a program on another phone, trust the author's key there with `sudo spi trust signing.pub`.

Apps made with the earlier Shield Compiler (`.shield`) still open. To change one of them, make it again in Java.
