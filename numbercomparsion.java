import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("please input the first number:");
        int num1 = scanner.nextInt();
        System.out.println("please input the second number:");
        int num2 = scanner.nextInt();
        if (num1 > num2) {
            System.out.println(num1 + " is larger than " + num2);
        } else if (num2 > num1) {
            System.out.println(num2 + " is larger than " + num2);
        } else {
            System.out.println("two numbers are equal.");
            scanner.close();
        }

    }

}