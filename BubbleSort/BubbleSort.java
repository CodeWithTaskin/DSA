package BubbleSort;

public class BubbleSort {
    static int[] bubble_sort(int[] arr) {
        int RNG = arr.length;
        for (int i = 0; i < RNG; i++) {
            for (int idx = 0; idx < RNG; idx++) {
                if ((idx + 1 < RNG) && (arr[idx] > arr[idx + 1])) {
                    int temp = arr[idx];
                    arr[idx] = arr[idx + 1];
                    arr[idx + 1] = temp;
                }
            }
        }
        return arr;
    }
    public static void main(String[] arg) {
        int[][] test = {
        // --- EDGE CASES (1-5) ---
        {},              // 1. Empty array
        {42},            // 2. Single element
        {1, 2, 3, 4, 5}, // 3. Already sorted
        {5, 4, 3, 2, 1}, // 4. Reverse sorted
        {1, 2, 1, 2, 1}, // 5. Small oscillating values

        // --- DUPLICATES & UNIFORMITY (6-10) ---
        {7, 7, 7, 7, 7, 7, 7},        // 6. All identical
        {1, 1, 2, 2, 1, 1, 2, 2},     // 7. Binary-like duplicates
        {10, 20, 10, 30, 10, 40, 10}, // 8. One value dominating
        {5, 5, 5, 1, 5, 5, 5},        // 9. Single outlier in middle
        {9, 1, 1, 1, 1, 1, 1, 1, 9},  // 10. Outliers at ends

        // --- NEGATIVE NUMBERS (11-15) ---
        {-1, -5, -2, -10, -3},     // 11. All negative
        {0, -1, 1, -2, 2},         // 12. Mixed positive/negative
        {-100, 100, -50, 50, 0},   // 13. Large spread mixed
        {-1, -1, -2, -2, 0, 0},    // 14. Negative duplicates
        {-999, -998, -1000, -997}, // 15. Large negative values

        // --- SMALL RANDOM SETS (16-25) ---
        {3, 1, 4, 1, 5, 9},              // 16. Digits of Pi
        {8, 6, 7, 5, 3, 0, 9},           // 17. Famous sequence
        {12, 11, 13, 5, 6},              // 18. Random mix
        {40, 10, 100, 30, 20},           // 19. Multiples of 10
        {2, 10, 8, 4, 6},                // 20. Even numbers
        {1, 9, 3, 7, 5},                 // 21. Odd numbers
        {15, 2, 8, 1, 19, 4},            // 22. Random small
        {10, 2, 3, 1, 5, 8, 9, 7, 4, 6}, // 23. Permutation of 1-10
        {1, 3, 5, 7, 9, 2, 4, 6, 8, 10}, // 24. Odds then evens
        {10, 9, 8, 7, 6, 1, 2, 3, 4, 5}, // 25. High then low

        // --- ALMOST SORTED (26-30) ---
        {1, 2, 3, 5, 4},             // 26. Last two swapped
        {2, 1, 3, 4, 5},             // 27. First two swapped
        {1, 5, 3, 4, 2},             // 28. Elements at ends swapped
        {1, 2, 10, 4, 5, 6, 7},      // 29. One element far out of place
        {1, 3, 2, 4, 6, 5, 7, 9, 8}, // 30. Multiple local swaps

        // --- LARGER RANDOM SETS (31-40) ---
        {23, 1, 56, 12, 90, 34, 2, 8, 11, 45},    // 31.
        {67, 89, 12, 34, 56, 78, 90, 11, 22, 33}, // 32.
        {5, 18, 3, 25, 12, 1, 30, 7, 14, 21},     // 33.
        {9, 4, 2, 7, 1, 8, 3, 6, 5, 0},           // 34.
        {50, 10, 40, 20, 30, 5, 45, 15, 35, 25},  // 35.
        {100, 1, 99, 2, 98, 3, 97, 4, 96, 5},     // 36.
        {12, 45, 78, 23, 56, 89, 34, 67, 90, 11}, // 37.
        {1, 10, 2, 9, 3, 8, 4, 7, 5, 6},          // 38.
        {88, 11, 77, 22, 66, 33, 55, 44, 99, 0},  // 39.
        {4, 8, 15, 16, 23, 42, 108, 15, 4, 8},    // 40.

        // --- LARGE VALUES & EXTREMES (41-50) ---
        {2147483647, 0, -2147483647},            // 41. Integer boundaries
        {1000000, 500, 1000000, 1, 0},           // 42. Huge gap between values
        {9999, 999, 99, 9, 0},                   // 43. Power of 10 decreases
        {12345, 54321, 13579, 24680},            // 44. Large arbitrary numbers
        {7, 14, 21, 28, 35, 42, 49, 56, 63, 70}, // 45. Multiples of 7 (sorted)
        {70, 63, 56, 49, 42, 35, 28, 21, 14, 7}, // 46. Multiples of 7 (reverse)
        {1, 10, 1, 100, 1, 1000, 1, 10000},      // 47. Rapidly increasing peaks
        {55, 22, 88, 11, 99, 33, 77, 44, 66, 0}, // 48.
        {10, 20, 30, 40, 50, 60, 70, 80, 90, 5}, // 49. Almost sorted (one at end)
        {5, 95, 10, 90, 15, 85, 20, 80, 25, 75}  // 50. High-low alternating
        };
        for (int i = 0; i < test.length; i++) {
            int[] arr = bubble_sort(test[i]);
            System.out.print(java.util.Arrays.toString(arr));
            System.out.print("\n\n");
        }
    }
    
}