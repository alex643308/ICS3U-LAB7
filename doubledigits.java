import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("please input the first double:");
        double num1 = scanner.nextDouble();
        System.out.println("Please input the second double:");
        double num2 = scanner.nextDouble();
        boolean result = (num1 > 0 && num1 < 1) && (num2 > 0 && num2 < 1);
        System.out.println(result);
            scanner.close();
        }
    }

