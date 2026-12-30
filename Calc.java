import java.util.Scanner;

class Calc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double a, b, result;
        int choice;

        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        System.out.print("Enter two numbers: ");
        a = sc.nextDouble();
        b = sc.nextDouble();

        switch (choice) {
            case 1:
                result = a + b;
                System.out.println("Result: " + result);
                break;

            case 2:
                result = a - b;
                System.out.println("Result: " + result);
                break;

            case 3:
                result = a * b;
                System.out.println("Result: " + result);
                break;

            case 4:
                if (b != 0) {
                    result = a / b;
                    System.out.println("Result: " + result);
                } else {
                    System.out.println("Division Not Possible");
                }
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}