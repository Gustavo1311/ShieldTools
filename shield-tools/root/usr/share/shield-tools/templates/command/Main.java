import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String name;
        if (args.length > 0) name = args[0];
        else {
            System.out.print("Name: ");
            Scanner in = new Scanner(System.in);
            name = in.hasNextLine() ? in.nextLine() : "";
        }
        System.out.println("Hello, " + name + "!");
    }
}
