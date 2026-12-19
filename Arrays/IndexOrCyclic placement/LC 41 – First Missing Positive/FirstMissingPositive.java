
import java.util.HashSet;

/*
 * LeetCode 41 - First Missing Positive
 *
 * Difficulty: Hard
 * Topics: Array, Hashing, Cyclic Sort
 * Pattern: In-place Index Placement
 *
 * PROBLEM:
 * Given an unsorted integer array nums, find the smallest
 * missing positive integer.
 *
 * INPUT:
 * nums = [3, 4, -1, 1]
 *
 * OUTPUT:
 * 2
 *
 * EXPLANATION:
 * 1 is present.
 * 2 is missing.
 * Therefore, answer = 2.
 *
 * -----------------------------------------------------
 * EXAMPLES
 * -----------------------------------------------------
 *
 * Example 1:
 * Input:  [1, 2, 0]
 * Output: 3
 *
 * Example 2:
 * Input:  [3, 4, -1, 1]
 * Output: 2
 *
 * Example 3:
 * Input:  [7, 8, 9, 11, 12]
 * Output: 1
 *
 * -----------------------------------------------------
 * EDGE CASES
 * -----------------------------------------------------
 *
 * []                    -> 1
 * [1]                   -> 2
 * [0]                   -> 1
 * [-1, -2]              -> 1
 * [1, 2, 3]             -> 4
 * [1, 1]                -> 2
 * [2, 2, 2]             -> 1
 * [3, 4, -1, 1]         -> 2
 * [7, 8, 9, 11, 12]     -> 1
 *
 * IMPORTANT OBSERVATION:
 *
 * For an array of length n, the answer must be between
 * 1 and n + 1.
 *
 * Correct index = number - 1
 *
 * Number 1 -> Index 0
 * Number 2 -> Index 1
 * Number 3 -> Index 2
 * Number 4 -> Index 3
 *
 * =====================================================
 * APPROACH 1: BRUTE FORCE
 * =====================================================
 *
 * ALGORITHM:
 *
 * 1. Start checking positive integers from 1.
 * 2. For each positive integer, traverse the array.
 * 3. Check whether that number exists.
 * 4. If it does not exist, return that number.
 * 5. If every number from 1 to n exists, return n + 1.
 *
 * PSEUDOCODE:
 *
 * n = nums.length
 *
 * for num from 1 to n + 1:
 *     found = false
 *
 *     for i from 0 to n - 1:
 *         if nums[i] == num:
 *             found = true
 *             break
 *
 *     if found == false:
 *         return num
 *
 * return n + 1
 *
 * TIME COMPLEXITY: O(n^2)
 * SPACE COMPLEXITY: O(1)
 *
 * =====================================================
 */

class Solution {

    public int firstMissingPositiveBrute(int[] nums) {

        int n = nums.length;

        for (int num = 1; num <= n + 1; num++) {

            boolean found = false;

            for (int i = 0; i < n; i++) {

                if (nums[i] == num) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                return num;
            }
        }

        return n + 1;
    }


    // =====================================================
    // APPROACH 2: HASHSET
    // =====================================================

    /*
     * ALGORITHM:
     *
     * 1. Insert all array elements into a HashSet.
     * 2. Start checking positive integers from 1.
     * 3. Check whether each positive integer exists.
     * 4. If a number does not exist, return it.
     * 5. If all numbers from 1 to n exist, return n + 1.
     *
     * PSEUDOCODE:
     *
     * create HashSet
     *
     * for each num in nums:
     *     set.add(num)
     *
     * for num from 1 to n + 1:
     *     if set does not contain num:
     *         return num
     *
     * return n + 1
     *
     * TIME COMPLEXITY: O(n) average
     * SPACE COMPLEXITY: O(n)
     *
     * =====================================================
     */

    public int firstMissingPositiveHashSet(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int n = nums.length;

        for (int num = 1; num <= n + 1; num++) {

            if (!set.contains(num)) {
                return num;
            }
        }

        return n + 1;
    }


    // =====================================================
    // APPROACH 3: CYCLIC SORT / IN-PLACE INDEX PLACEMENT
    // OPTIMAL APPROACH
    // =====================================================

    /*
     * ALGORITHM:
     *
     * 1. Find the array length n.
     * 2. Traverse the array using a for loop.
     * 3. Check whether the current number is between 1 and n.
     * 4. Calculate its correct index: nums[i] - 1.
     * 5. Check whether the number is already at its
     *    correct index.
     * 6. If not, swap it with the number at its
     *    correct index.
     * 7. Continue swapping using the while loop until
     *    the current index is settled.
     * 8. Traverse the array again.
     * 9. If nums[i] != i + 1, return i + 1.
     * 10. If every position is correct, return n + 1.
     *
     * PSEUDOCODE:
     *
     * n = nums.length
     *
     * for i from 0 to n - 1:
     *
     *     while nums[i] >= 1 AND nums[i] <= n AND
     *           nums[i] != nums[nums[i] - 1]:
     *
     *         correctIndex = nums[i] - 1
     *         swap nums[i] and nums[correctIndex]
     *
     * for i from 0 to n - 1:
     *
     *     if nums[i] != i + 1:
     *         return i + 1
     *
     * return n + 1
     *
     * TIME COMPLEXITY: O(n)
     * AUXILIARY SPACE COMPLEXITY: O(1)
     *
     * =====================================================
     */

    public int firstMissingPositive(int[] nums) {

        int n = nums.length;

        for (int i = 0; i < n; i++) {

            while (nums[i] >= 1 &&
                   nums[i] <= n &&
                   nums[i] != nums[nums[i] - 1]) {

                int c = nums[i] - 1;

                int t = nums[i];
                nums[i] = nums[c];
                nums[c] = t;
            }
        }

        for (int i = 0; i < n; i++) {

            if (nums[i] != i + 1) {
                return i + 1;
            }
        }

        return n + 1;
    }
}

/*
 * =====================================================
 * COMPLEXITY COMPARISON
 * =====================================================
 *
 * Approach 1: Brute Force
 * Time:  O(n^2)
 * Space: O(1)
 *
 * Approach 2: HashSet
 * Time:  O(n) average
 * Space: O(n)
 *
 * Approach 3: Cyclic Sort
 * Time:  O(n)
 * Space: O(1)
 *
 * BEST APPROACH:
 * Cyclic Sort / In-place Index Placement
 *
 * =====================================================
 */
