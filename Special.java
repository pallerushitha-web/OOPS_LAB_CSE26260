import java.util.Scanner;

class Special {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num, digit, sum = 0;

        System.out.print("Enter a number: ");
        num = sc.nextInt();

        while (num > 0) {
            digit = num % 10;
            sum = sum + digit;
            num = num / 10;
        }

        if (sum % 2 == 0) {
            System.out.println("Special Number");
        } else {
            System.out.println("Not a Special Number");
        }
    }
}