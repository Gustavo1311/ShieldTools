# Shield Tools

Tools to create apps for **Shield OS**, the operating system that runs inside [Shield App](https://github.com/Gustavo1311/ShieldApp).

| Folder | Contents |
|---|---|
| `shield-tools/` | **Shield Tools**: creates, tests and installs projects, with templates |
| `shield-compiler/` | **Shield Compiler**: compiles the Java project and creates the signed `.spi` |

## Install

This repository only has the source code. The packages are built, signed and published by the [ShieldApp repository](https://github.com/Gustavo1311/ShieldApp/releases). In the Shield OS Terminal:

```bash
spi install shield-tools
```

## Create an app

```bash
shield-tools new counter          # creates a project from a template
edit counter/Main.java            # write the code
shield-tools run counter          # compiles it and opens it to test
shield-tools install counter      # installs it; the app appears in the menu
shield-compiler counter           # only compiles and creates the .spi
```

Programs are written in Java:

```java
import shield.*;

public class Main extends App {
    int total = Shield.load("total", 0);

    public void screen() {
        text("Total: " + total);
        button("Add", () -> Shield.save("total", ++total));
    }
}
```

It also has text fields, switches, lists, several screens, timers, files, commands, sensors, location and internet. A class with a normal `main` method becomes a command for the Terminal. `man shield-tools` explains all of it, with examples.

When something is wrong, the compiler shows every mistake, where it is, what it means and how to fix it:

```
Error in Main.java, line 8, column 57

  8 |         button("Add", () -> Shield.save("total", ++totl));
    |                                                    ^^^^

"totl" does not exist.
Meaning: the code uses a name that was not created, or that only exists in another block.
How to fix: check the spelling (capital letters count) or create it first, as in: int totl = 0;
```

Each program runs in its own isolated Android process, without files, network or hardware. It asks Shield OS for everything, and the kernel checks the permissions the compiler found in the code. The vault, the keys and `sudo` are always out of reach. To use a program on another phone, trust the author's key there with `sudo spi trust signing.pub`.

## Development

ShieldApp includes this repository as a git submodule, and its tests cover the tools. The Java compiler and the `shield` classes are in `packages/java` of ShieldApp.
