import java.util.Scanner;

public class HelloApp {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter your name: ");
            String name = sc.nextLine();

            System.out.println("Hello, " + name + "!");
        }
    }
}