import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LocalDate myObj = LocalDate.now();
        LocalTime time = LocalTime.now();
        System.out.println("Current date time:" + myObj + " " +  time);
                scanner.close();
            }
        }