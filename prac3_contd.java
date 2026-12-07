
import java.util.Scanner;

public class prac3_contd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===== JAVA PROGRAMS =====");
        System.out.println("1. Find Greatest Number");
        System.out.println("2. Check Prime Number");
        System.out.println("3. Reverse a Series");
        System.out.print("Choose a program: ");

        int choice = input.nextInt();

        switch (choice) {

            case 1:
                System.out.print("How many numbers? ");
                int n = input.nextInt();

                int[] numbers = new int[n];

                System.out.println("Enter the numbers:");

                for (int i = 0; i < n; i++) {
                    numbers[i] = input.nextInt();
                }

                int greatest = numbers[0];

                for (int i = 1; i < n; i++) {
                    if (numbers[i] > greatest) {
                        greatest = numbers[i];
                    }
                }

                System.out.println("Greatest number: " + greatest);
                break;

            case 2:
                System.out.print("Enter a number: ");
                int num = input.nextInt();

                boolean prime = true;

                if (num <= 1) {
                    prime = false;
                } else {
                    for (int i = 2; i < num; i++) {
                        if (num % i == 0) {
                            prime = false;
                            break;
                        }
                    }
                }

                if (prime) {
                    System.out.println(num + " is a prime number.");
                } else {
                    System.out.println(num + " is not a prime number.");
                }
                break;

            case 3:
                System.out.print("How many numbers? ");
                int size = input.nextInt();

                int[] series = new int[size];

                System.out.println("Enter the numbers:");

                for (int i = 0; i < size; i++) {
                    series[i] = input.nextInt();
                }

                System.out.println("Reversed series:");

                for (int i = size - 1; i >= 0; i--) {
                    System.out.print(series[i] + " ");
                }
                break;

            default:
                System.out.println("Invalid choice!");
        }

        input.close();
    }
}
