package ProjectSet_1;

import java.util.Scanner;

public class Task2_Prime_Number {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();

        // Assume number is prime initially
        boolean isPrime = true;

        // Prime numbers are greater than 1
        if (num <= 1) {
            isPrime = false;
        } else {
            // Check divisibility from 2 up to num-1
            for (int i = 2; i < num; i++) {
                if (num % i == 0) {
                    // If divisible, then it's not prime
                    isPrime = false;
                    break;
                }
            }
        }

        // Print the result
        if (isPrime) {
            System.out.println(num + " is a PRIME number.");
        } else {
            System.out.println(num + " is NOT a prime number.");
        }

        scanner.close();
    }
}
