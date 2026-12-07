
import java.util.Scanner;

public class prac3 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== JAVA PROGRAMS =====");
        System.out.println("1. Calculate Average");
        System.out.println("2. Student Medal");
        System.out.println("3. Employee Bonus");

        System.out.print("Choose a program: ");
        int choice = input.nextInt();

        switch (choice) {

            case 1:

                double[] numbers = new double[5];
                double sum = 0;

                System.out.println("Enter 5 numbers:");

                for (int i = 0; i < 5; i++) {
                    numbers[i] = input.nextDouble();
                    sum += numbers[i];
                }

                double average = sum / 5;

                System.out.println("Average: " + average);

                break;

            case 2:

                System.out.print("Enter grade: ");
                double grade = input.nextDouble();

                System.out.print("Completed semester? (true/false): ");
                boolean completed = input.nextBoolean();

                if (grade >= 3.5) {

                    if (completed) {
                        System.out.println("Congratulations! You get a medal.");
                    } else {
                        System.out.println("Semester not completed. No medal.");
                    }

                } else {
                    System.out.println("Grade is too low. No medal.");
                }

                break;

            case 3:

                System.out.print("Enter sales target percentage: ");
                int sales = input.nextInt();

                System.out.print("Enter attendance percentage: ");
                int attendance = input.nextInt();

                int bonus;

                if (sales >= 95) {

                    if (attendance == 100) {
                        bonus = 60;
                    } else if (attendance == 90) {
                        bonus = 40;
                    } else {
                        bonus = 5;
                    }

                } else if (sales >= 80) {

                    if (attendance == 100) {
                        bonus = 40;
                    } else if (attendance == 90) {
                        bonus = 20;
                    } else {
                        bonus = 5;
                    }

                } else {
                    bonus = 5;
                }

                System.out.println("Bonus: " + bonus + "%");

                break;

            default:
                System.out.println("Invalid choice!");

        }

        input.close();
    }
}
