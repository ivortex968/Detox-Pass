import java.util.Scanner;

public class FuelConsumption {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the no of liters to fill the tank");
        if (!sc.hasNextInt()) {
             // Handle non-integer input if necessary, but problem implies integers or handling numbers.
             // Given the strict format, assume valid integers or just standard reading.
             System.exit(0);
        }
        int liters = sc.nextInt();

        if (liters <= 0) {
            System.out.println(liters + " is an Invalid Input");
            return;
        }

        System.out.println("Enter the distance covered");
        if (!sc.hasNextInt()) {
             System.exit(0);
        }
        int distance = sc.nextInt();

        if (distance <= 0) {
            System.out.println(distance + " is an Invalid Input");
            return;
        }

        double litersPer100 = ((double)liters / distance) * 100;

        double miles = distance * 0.6214;
        double gallons = liters * 0.2642;
        double milesPerGallon = miles / gallons;

        System.out.println("Liters/100KM");
        System.out.printf("%.2f\n", litersPer100);

        System.out.println("Miles/gallons");
        System.out.printf("%.2f\n", milesPerGallon);
    }
}
