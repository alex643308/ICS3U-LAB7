import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("input the first digit:");
        int num1 = scanner.nextInt();
        System.out.println("input the second digit:");
        int num2 = scanner.nextInt();
        System.out.println("input the third digit:");
        int num3 = scanner.nextInt();
        if (num1 + num2 == num3) {
            System.out.println("true");
        } else {
            System.out.println("false");
            scanner.close();
        }
    }
}