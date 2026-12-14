
/*
 * LeetCode 1089 - Duplicate Zeros
 *
 * Problem:
 * Given a fixed-length integer array, duplicate each occurrence
 * of zero, shifting the remaining elements to the right.
 *
 * Elements beyond the original array length are discarded.
 * Modify the original array in-place.
 *
 * Example:
 * Input:  [1,0,2,3,0,4,5,0]
 * Output: [1,0,0,2,3,0,0,4]
 *
 * =========================================================
 * STEP-BY-STEP APPROACH TO SOLVE THE PROBLEM
 * =========================================================
 *
 * Step 1: Understand the requirement.
 *         Every zero must be duplicated.
 *         Array length must remain unchanged.
 *
 * Step 2: Identify the difficulty.
 *         Inserting elements from the beginning shifts
 *         other elements and may overwrite original values.
 *
 * Step 3: Think of a simple approach.
 *         Create a temporary array and copy elements,
 *         adding every zero twice.
 *
 * Step 4: Identify a better approach.
 *         We need to modify the original array without
 *         using another array.
 *
 * Step 5: Count the zeros.
 *         Find how many additional positions are needed.
 *
 * Step 6: Use two pointers.
 *         i -> Original array position.
 *         j -> Virtual expanded array position.
 *
 * Step 7: Traverse backwards.
 *         Copy elements from right to left to avoid
 *         overwriting values that are still needed.
 *
 * Step 8: Handle zeros.
 *         When the original element is zero, write it twice.
 *
 * Step 9: Check array boundaries.
 *         Write only when j < n.
 *
 * =========================================================
 * APPROACH 1: BRUTE FORCE - TEMPORARY ARRAY
 * =========================================================
 *
 * Algorithm:
 * 1. Create a temporary array of the same length.
 * 2. Traverse the original array.
 * 3. Copy each element into the temporary array.
 * 4. If the element is zero, copy zero one more time.
 * 5. Stop when the temporary array reaches its length.
 * 6. Copy the temporary array back into the original array.
 *
 * Time Complexity: O(n)
 * Auxiliary Space: O(n)
 *
 * =========================================================
 * APPROACH 2: OPTIMAL - TWO POINTERS
 * =========================================================
 *
 * Algorithm:
 * 1. Count the zeros in the array.
 * 2. Initialize j = n + zeros - 1.
 * 3. Traverse the original array backwards using i.
 * 4. If j < n, copy arr[i] into arr[j].
 * 5. If arr[i] is zero, move j backwards and write
 *    another zero if j < n.
 * 6. Decrease j after processing the element.
 *
 * Time Complexity: O(n)
 * Auxiliary Space: O(1)
 *
 * IMPORTANT:
 * Use backward traversal to avoid overwriting
 * original array elements before processing them.
 */

import java.util.Arrays;

class Solution {

    // APPROACH 1: BRUTE FORCE - TEMPORARY ARRAY

    public void duplicateZerosBrute(int[] arr) {

        int n = arr.length;
        int[] temp = new int[n];

        int j = 0;

        for (int i = 0; i < n && j < n; i++) {

            temp[j] = arr[i];
            j++;

            if (arr[i] == 0 && j < n) {
                temp[j] = 0;
                j++;
            }
        }

        // Copy temporary array into original array
        for (int i = 0; i < n; i++) {
            arr[i] = temp[i];
        }
    }


    // APPROACH 2: OPTIMAL - TWO POINTERS
    // Using FOR loop and backward traversal

    public void duplicateZeros(int[] arr) {

        int n = arr.length;
        int zeros = 0;

        // Step 1: Count zeros
        for (int i = 0; i < n; i++) {

            if (arr[i] == 0) {
                zeros++;
            }
        }

        // Step 2: Initialize virtual pointer
        int j = n + zeros - 1;

        // Step 3: Traverse backwards
        for (int i = n - 1; i >= 0; i--) {

            // Copy element if destination is inside array
            if (j < n) {
                arr[j] = arr[i];
            }

            // Duplicate zero
            if (arr[i] == 0) {

                j--;

                if (j < n) {
                    arr[j] = 0;
                }
            }

            // Move virtual pointer backwards
            j--;
        }
    }
}


/*
 * =========================================================
 * DRY RUN - OPTIMAL APPROACH
 * =========================================================
 *
 * Input:
 * arr = [1,0,2,3,0,4,5,0]
 *
 * n = 8
 * zeros = 3
 *
 * Initial:
 * i = 7
 * j = 8 + 3 - 1 = 10
 *
 * Process backwards:
 *
 * i = 7, arr[i] = 0
 * j = 10 -> outside array
 * Duplicate cannot fit.
 * j becomes 8.
 *
 * i = 6, arr[i] = 5
 * j = 8 -> outside array
 * j becomes 7.
 *
 * i = 5, arr[i] = 4
 * Place 4 at index 7.
 * j becomes 6.
 *
 * i = 4, arr[i] = 0
 * Place 0 at index 6.
 * Move j to 5 and place another 0.
 * j becomes 4.
 *
 * i = 3, arr[i] = 3
 * Place 3 at index 4.
 * j becomes 3.
 *
 * i = 2, arr[i] = 2
 * Place 2 at index 3.
 * j becomes 2.
 *
 * i = 1, arr[i] = 0
 * Place 0 at index 2.
 * Move j to 1 and place another 0.
 * j becomes 0.
 *
 * i = 0, arr[i] = 1
 * Place 1 at index 0.
 *
 * Final array:
 * [1,0,0,2,3,0,0,4]
 *
 * =========================================================
 * COMPLEXITY COMPARISON
 * =========================================================
 *
 * Brute Force:
 * Time: O(n)
 * Auxiliary Space: O(n)
 *
 * Optimal:
 * Time: O(n)
 * Auxiliary Space: O(1)
 */
