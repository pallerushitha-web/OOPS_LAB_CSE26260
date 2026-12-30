import java.util.Scanner;

class Bill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double bill;

        System.out.print("Enter bill amount: ");
        bill = sc.nextDouble();

        if (bill > 1000) {
            System.out.println("Discount Applicable");
        } else {
            System.out.println("Discount Not Applicable");
        }
    }
}