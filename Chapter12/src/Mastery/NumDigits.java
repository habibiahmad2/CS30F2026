package Mastery;


/*
 * NumDigits.java
 * Counts the number of digits in an integer.
 * Student Name
 */

import java.util.Scanner;

/**
 * The NumDigits application counts the digits in an integer.
 */
public class NumDigits {

    /**
     * Returns the number of digits in an integer.
     * pre: none
     * post: The number of digits has been returned.
     */
    public static int numDigits(int n) {

        if (n >= -9 && n <= 9) {
            return(1);
        } else {
            return(1 + numDigits(n / 10));
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number, digits;

        System.out.print("Enter an integer: ");
        number = input.nextInt();

        digits = numDigits(number);

        System.out.println("Number of digits: " + digits);
    }
}
