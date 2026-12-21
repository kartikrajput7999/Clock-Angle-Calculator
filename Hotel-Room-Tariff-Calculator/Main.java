
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Room Type (S/D/U): ");
        char room = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter Number of Nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak Season (Yes/No): ");
        boolean peak = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Weekend (Yes/No): ");
        boolean weekend = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Breakfast (Yes/No): ");
        boolean breakfast = sc.next().equalsIgnoreCase("Yes");

        double baseRate;

        switch (room) {
            case 'S':
                baseRate = 2500;
                break;
            case 'D':
                baseRate = 4000;
                break;
            case 'U':
                baseRate = 7000;
                break;
            default:
                System.out.println("Invalid Room Type");
                sc.close();
                return;
        }

        if (nights <= 0) {
            System.out.println("Invalid Number of Nights");
            sc.close();
            return;
        }

        if (peak) {
            baseRate += baseRate * 0.25;
        }

        if (weekend) {
            baseRate += 500;
        }

        if (breakfast) {
            baseRate += 350;
        }

        double total = baseRate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", baseRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);

        sc.close();
    }
}

