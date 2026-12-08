package Mastery;


/*
 * TernarySearch.java
 * Tests the ternary search method.
 * Student Name
 */

import java.util.Scanner;

/**
 * The TernarySearch application tests ternary search.
 */
public class TernarySearch {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] test = {2, 5, 8, 12, 15, 19, 23, 27, 30, 34};
        int searchNum, location;

        System.out.print("Enter a number to search for: ");
        searchNum = input.nextInt();

        while (searchNum != -1) {

            location = Searches.ternarySearch(test, 0,
                                               test.length - 1, searchNum);

            System.out.println("Number at position: " + location);

            System.out.print("Enter a number to search for: ");
            searchNum = input.nextInt();
        }
    }
}
