import java.util.Scanner;

class Count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n, num, count = 0;

        System.out.print("Enter total numbers: ");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter number: ");
            num = sc.nextInt();

            if (num % 5 == 0) {
                count++;
            }
        }

        System.out.println("Count of numbers divisible by 5: " + count);
    }
}