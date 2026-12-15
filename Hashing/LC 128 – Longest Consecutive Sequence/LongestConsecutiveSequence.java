
import java.util.Arrays;
import java.util.HashSet;

class LongestConsecutiveSequence {

    /*
     * LeetCode 128 - Longest Consecutive Sequence
     *
     * Input:
     * nums = [100, 4, 200, 1, 3, 2]
     *
     * Output:
     * 4
     *
     * Longest sequence:
     * 1 -> 2 -> 3 -> 4
     */

    // =====================================================
    // APPROACH 1: SORTING
    // =====================================================

    /*
     * STEPS TO APPROACH:
     *
     * 1. Sort the array in ascending order.
     * 2. Initialize count = 1 and longest = 1.
     * 3. Traverse the sorted array from index 1.
     * 4. If current element equals previous element,
     *    skip it because it is a duplicate.
     * 5. If current element = previous element + 1,
     *    increment count.
     * 6. Otherwise, reset count = 1.
     * 7. Update longest whenever count increases.
     * 8. Return longest.
     */

    // Time Complexity: O(n log n)
    // Space Complexity: Depends on sorting implementation

    public int longestConsecutiveSorting(int[] nums) {

        if (nums.length == 0) {
            return 0;
        }

        Arrays.sort(nums);

        int count = 1;
        int longest = 1;

        for (int i = 1; i < nums.length; i++) {

            if (nums[i] == nums[i - 1]) {
                continue;
            }

            if (nums[i] == nums[i - 1] + 1) {
                count++;
            } else {
                count = 1;
            }

            longest = Math.max(longest, count);
        }

        return longest;
    }


    // =====================================================
    // APPROACH 2: HASHSET (OPTIMAL)
    // =====================================================

    /*
     * STEPS TO APPROACH:
     *
     * 1. Insert all array elements into a HashSet.
     * 2. Initialize longest = 0.
     * 3. Traverse every unique number in the HashSet.
     * 4. Check whether num - 1 exists.
     * 5. If num - 1 exists, skip the number because
     *    it is not the beginning of a sequence.
     * 6. If num - 1 does not exist, it is a starting point.
     * 7. Initialize currentNum = num and count = 1.
     * 8. Check whether currentNum + 1 exists.
     * 9. If it exists, increment currentNum and count.
     * 10. Update longest with the maximum count.
     * 11. Return longest.
     */

    // Time Complexity: O(n) average
    // Space Complexity: O(n)

    public int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        // Step 1: Insert all numbers into HashSet
        for (int num : nums) {
            set.add(num);
        }

        int longest = 0;

        // Step 2: Check every unique number
        for (int num : set) {

            // Step 3: Identify the starting number
            if (!set.contains(num - 1)) {

                int currentNum = num;
                int count = 1;

                // Step 4: Count consecutive numbers
                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    count++;
                }

                // Step 5: Update longest sequence
                longest = Math.max(longest, count);
            }
        }

        return longest;
    }
}
