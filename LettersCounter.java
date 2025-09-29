import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please input a sentence:");
        String sent = scanner.nextLine();
        int letters = 0;
        int spaces = 0;
        int digits = 0;
        int others = 0;
        for (int i = 0; i < sent.length(); i++) {
            char ch = sent.charAt(i);
            if (Character.isLetter(ch)) {
                letters++;
            } if (Character.isDigit(ch)) {
                digits++;
            } if (Character.isSpaceChar(ch)) {
                        spaces++;
                    }
                }
                System.out.println("Letters : " + letters);
                System.out.println("Spaces : " + spaces);
                System.out.println("Digits : " + digits);
                scanner.close();
            }
        }