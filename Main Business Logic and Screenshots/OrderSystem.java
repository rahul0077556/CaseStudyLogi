import java.util.Scanner;

public class OrderSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter total orders : ");
        int numCustomers = scanner.nextInt();
        System.out.print("Enter total no. of delivery boys : ");
        int numDrivers = scanner.nextInt();
        int[] orderTime = new int[numCustomers];
        int[] travelTime = new int[numCustomers];

        System.out.println("\nEnter order time and travel time for each customer : ");
        for (int i = 0; i < numCustomers; i++) {
            System.out.print("customer " + (i + 1) + " - order Time: ");
              orderTime[i] = scanner.nextInt();

             System.out.print("customer " + (i + 1) + " - travel Time: ");
            travelTime[i] = scanner.nextInt();
        }
           int[] driverFreeAt = new int[numDrivers];

         System.out.println("\nFinal Dilevery Result : ");
        for (int i = 0; i < numCustomers; i++) {
            boolean assigned = false;

            for (int j = 0; j < numDrivers; j++) {
                if (driverFreeAt[j] <= orderTime[i]) {
                    driverFreeAt[j] = orderTime[i] + travelTime[i];
                     System.out.println("Customer " + (i + 1) + " is assigned to Driver " + (j + 1));
                     assigned = true;
                    break;
                }
            }

            if (!assigned) {
                System.out.println("customer " + (i + 1) + " - No Food :-(");
            }
        }

        scanner.close();
    }
}
