import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] Array1 = {1, 232, 43, 10};
        int[] Array2 = {1, 232, 43, 10};
        for (int i = 0; i < Array1.length; i++) {
             if (Array1[i] == Array2[i]) {
                System.out.println("true");
            } else {
                System.out.println("false");
            }
            scanner.close();
        }
    }
}
