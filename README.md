# Shield Tools

Tools to create apps for **Shield OS**, the operating system that runs inside [Shield App](https://github.com/Gustavo1311/ShieldApp).

| Folder | Contents |
|---|---|
| `shield-tools/` | **Shield Tools**: creates, tests and installs projects, with templates |
| `shield-compiler/` | **Shield Compiler**: compiles the project and explains every mistake |

## Install

This repository only has the source code. The packages are built, signed and published by the [ShieldApp repository](https://github.com/Gustavo1311/ShieldApp/releases). In the Shield OS Terminal:

```bash
spi install shield-tools
```

## Create an app

```bash
shield-tools new counter          # creates a project from a template
edit counter/main.shield          # write the code
shield-tools run counter          # compiles it and opens it to test
shield-tools install counter      # installs it; the app appears in the menu
shield-compiler counter           # only compiles and creates the .spi
```

Apps are written in a small language made to be easy:

```
app "Counter"

saved var total = 0

screen
    text "Total: {total}"
    button "Add"
        total = total + 1
    end
end
```

It also has text fields, switches, lists, several screens, functions, timers, vibration, location and internet. `man shield-tools` explains all of it, with examples.

When something is wrong, the compiler shows every mistake, where it is, what it means and how to fix it:

```
Error in main.shield, line 8, column 17

  8 |         total = totl + 1
    |                 ^^^^

"totl" does not exist.
Meaning: the code uses a name that was not created yet.
How to fix: did you mean "total"? If not, create it first with: var totl = 0
```

Apps run isolated in a virtual machine inside Shield OS. They only reach their own data and the permissions the compiler found in the code, which the kernel checks. To use an app on another phone, trust the author's key there with `sudo spi trust signing.pub`.

## Development

ShieldApp includes this repository as a git submodule. Its build compiles `shield-compiler/src/Main.java` and its tests cover the compiler and the apps. The order of `OPS` in `Main.java` must match `appvm.cpp` in ShieldApp: only add at the end.
