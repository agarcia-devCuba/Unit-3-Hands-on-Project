import java.util.Scanner;

public class SmartRetailCheckout {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Smart Retail Checkout ===");

        System.out.print("Enter category (G = Grocery, E = Electronics, C = Clothing, H = Household): ");
        String categoryInput = input.nextLine().trim().toUpperCase();

        while (categoryInput.isEmpty()) {
            System.out.print("Category cannot be empty. Enter category (G/E/C/H): ");
            categoryInput = input.nextLine().trim().toUpperCase();
        }

        char category = categoryInput.charAt(0);

        System.out.print("Enter quantity: ");
        int qty = input.nextInt();

        while (qty <= 0) {
            System.out.print("Quantity must be greater than 0. Enter quantity again: ");
            qty = input.nextInt();
        }


        System.out.print("Enter unit price: ");
        double price = input.nextDouble();

        while (price <= 0) {
            System.out.print("Unit price must be greater than 0. Enter unit price again: ");
            price = input.nextDouble();
        }

        input.nextLine(); // Clear scanner buffer


        System.out.print("Is the customer a member? (Y/N): ");
        String memberInput = input.nextLine().trim().toUpperCase();

        while (!memberInput.equals("Y") && !memberInput.equals("N")) {
            System.out.print("Invalid input. Enter Y or N for member status: ");
            memberInput = input.nextLine().trim().toUpperCase();
        }

        boolean isMember = memberInput.equals("Y");


        System.out.print("Is this a clearance item? (Y/N): ");
        String clearanceInput = input.nextLine().trim().toUpperCase();

        while (!clearanceInput.equals("Y") && !clearanceInput.equals("N")) {
            System.out.print("Invalid input. Enter Y or N for clearance status: ");
            clearanceInput = input.nextLine().trim().toUpperCase();
        }

        boolean isClearance = clearanceInput.equals("Y");


        System.out.print("Enter coupon code or press Enter if none: ");
        String coupon = input.nextLine().trim();

        double subtotal = qty * price;


        double baseDiscountRate;

        if (qty >= 20) {
            baseDiscountRate = 0.12;
        } else if (qty >= 10) {
            baseDiscountRate = 0.07;
        } else if (qty >= 5) {
            baseDiscountRate = 0.03;
        } else {
            baseDiscountRate = 0.0;
        }


        double discountRate = baseDiscountRate;

        if (isMember && subtotal >= 200) {
            discountRate += 0.05;
        }


        double discountedSubtotal = subtotal;

        if (discountRate > 0) {
            double discountAmount = subtotal * discountRate;
            discountedSubtotal = subtotal - discountAmount;
        }


        boolean couponApplied = false;

        if (coupon.equalsIgnoreCase("SAVE10") && !isClearance) {
            discountedSubtotal = Math.max(0, discountedSubtotal - 10);
            couponApplied = true;
        }


        double taxRate;

        switch (category) {
            case 'G':
                taxRate = 0.00;
                break;
            case 'E':
                taxRate = 0.08;
                break;
            case 'C':
                taxRate = 0.06;
                break;
            case 'H':
                taxRate = 0.05;
                break;
            default:
                taxRate = 0.07;
                break;
        }

        double tax = discountedSubtotal * taxRate;
        double finalTotal = discountedSubtotal + tax;


        boolean highRisk = (subtotal > 1000 && !isMember) ||
                (qty > 50) ||
                (price > 500 && category == 'E');


        String riskLabel = highRisk ? "HIGH_RISK" : "NORMAL";

        System.out.println("\n--- Receipt ---");
        System.out.printf("Category: %c%n", category);
        System.out.printf("Qty: %d%n", qty);
        System.out.printf("Unit Price: $%.2f%n", price);
        System.out.printf("Member: %s%n", isMember ? "Yes" : "No");
        System.out.printf("Clearance Item: %s%n", isClearance ? "Yes" : "No");
        System.out.printf("Coupon Entered: %s%n", coupon.isEmpty() ? "None" : coupon);
        System.out.printf("Coupon Applied: %s%n", couponApplied ? "Yes" : "No");
        System.out.printf("Subtotal: $%.2f%n", subtotal);
        System.out.printf("Discount Rate: %.0f%%%n", discountRate * 100);
        System.out.printf("After Discounts: $%.2f%n", discountedSubtotal);
        System.out.printf("Tax Rate: %.0f%%%n", taxRate * 100);
        System.out.printf("Tax: $%.2f%n", tax);
        System.out.printf("Final Total: $%.2f%n", finalTotal);
        System.out.println("Risk Flag: " + riskLabel);

        input.close();
    }
}