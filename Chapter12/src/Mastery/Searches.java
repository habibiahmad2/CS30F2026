package Mastery;
/*
 * Searches.java
 * Searching methods.
 * Student Name
 */

/**
 * The Searches class contains searching algorithms.
 */
public class Searches {

    /**
     * Searches items array for goal using binary search.
     * pre: items is sorted from low to high.
     * post: Position of goal has been returned,
     * or -1 has been returned if goal not found.
     */
    public static int binarySearch(int[] items, int start,
                                   int end, int goal) {

        if (start > end) {
            return(-1);
        } else {
            int mid = (start + end) / 2;

            if (goal == items[mid]) {
                return(mid);
            } else if (goal < items[mid]) {
                return(binarySearch(items, start, mid - 1, goal));
            } else {
                return(binarySearch(items, mid + 1, end, goal));
            }
        }
    }

    /**
     * Searches items array for goal using ternary search.
     * pre: items is sorted from low to high.
     * post: Position of goal has been returned,
     * or -1 has been returned if goal not found.
     */
    public static int ternarySearch(int[] items, int start,
                                    int end, int goal) {

        if (start > end) {
            return(-1);
        } else {
            int mid1 = start + (end - start) / 3;
            int mid2 = end - (end - start) / 3;

            if (goal == items[mid1]) {
                return(mid1);
            } else if (goal == items[mid2]) {
                return(mid2);
            } else if (goal < items[mid1]) {
                return(ternarySearch(items, start, mid1 - 1, goal));
            } else if (goal > items[mid2]) {
                return(ternarySearch(items, mid2 + 1, end, goal));
            } else {
                return(ternarySearch(items, mid1 + 1, mid2 - 1, goal));
            }
        }
    }
}
