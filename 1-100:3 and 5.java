import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < 100; i++) {
            System.out.println(i/3);
            System.out.println(i/5);
            scanner.close();
        }
    }
}