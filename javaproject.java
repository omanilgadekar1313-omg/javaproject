import java.util.Scanner;

public class javaproject {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Input prices for items ---
        System.out.print("Enter price of first item (₹): ");
        double item1 = sc.nextDouble();

        System.out.print("Enter price of second item (₹): ");
        double item2 = sc.nextDouble();

        System.out.print("Enter price of third item (₹): ");
        double item3 = sc.nextDouble();

        // --- Calculate total and tax ---
        double total = item1 + item2 + item3;
        double tax = total * 0.10; // 10% GST
        double finalPrice = total + tax;

        // --- Display formatted result ---
        System.out.println("\n--- Shopping Cart Summary ---");
        System.out.printf("Total (before tax): ₹%.2f%n", total);
        System.out.printf("GST (10%%): ₹%.2f%n", tax);
        System.out.printf("Final Amount: ₹%.2f%n", finalPrice);

        sc.close();
    }
}