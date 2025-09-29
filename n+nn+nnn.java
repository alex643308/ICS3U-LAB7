import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("input a integer: ");
        int n = scanner.nextInt();
        int nn = n * 10 + n;
        int nnn = n * 100 + n * 10 + n;
        System.out.println(+ n );
        System.out.println(+ nn );
        System.out.println(+ nnn );
                scanner.close();
            }
        }