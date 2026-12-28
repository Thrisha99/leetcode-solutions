
import java.util.HashMap;
import java.util.Map;

/*
 * LEETCODE 560 - SUBARRAY SUM EQUALS K
 *
 * TOPIC:
 * Arrays -> Prefix Sum -> HashMap
 *
 * PATTERN:
 * Prefix Sum + HashMap Frequency Counting
 *
 * PROBLEM:
 * Given an integer array nums and an integer k,
 * return the total number of continuous, non-empty
 * subarrays whose sum equals k.
 *
 * EXAMPLE:
 * nums = [1, 1, 1], k = 2
 * Output = 2
 *
 * CONSTRAINTS:
 * 1 <= nums.length <= 2 * 10^4
 * -1000 <= nums[i] <= 1000
 * -10^7 <= k <= 10^7
 *
 * IMPORTANT:
 * A subarray must be continuous and non-empty.
 */


// ==================================================
// APPROACH 1: BRUTE FORCE
// ==================================================

class BruteForceSolution {

    public int subarraySum(int[] nums, int k) {

        int count = 0;

        for (int i = 0; i < nums.length; i++) {

            int sum = 0;

            for (int j = i; j < nums.length; j++) {

                sum += nums[j];

                if (sum == k) {
                    count++;
                }
            }
        }

        return count;
    }
}

/*
 * ALGORITHM:
 *
 * 1. Initialize count = 0.
 * 2. Select each index as the starting position.
 * 3. Initialize sum = 0 for each starting position.
 * 4. Extend the subarray using another loop.
 * 5. Add each new element to sum.
 * 6. If sum == k, increment count.
 * 7. Return count.
 *
 * TIME COMPLEXITY: O(n^2)
 * SPACE COMPLEXITY: O(1)
 */


// ==================================================
// APPROACH 2: PREFIX SUM + HASHMAP (OPTIMAL)
// ==================================================

class Solution {

    public int subarraySum(int[] nums, int k) {

        // Store prefix sum frequencies
        Map<Integer, Integer> map = new HashMap<>();

        // Empty prefix
        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int i = 0; i < nums.length; i++) {

            // Calculate current prefix sum
            sum += nums[i];

            // Find required previous prefix sum
            int rem = sum - k;

            // Add frequency of required prefix sum
            if (map.containsKey(rem)) {
                count += map.get(rem);
            }

            // Update current prefix sum frequency
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}

/*
 * ALGORITHM:
 *
 * 1. Create a HashMap to store prefix sum frequencies.
 * 2. Initialize map with 0 -> 1.
 * 3. Initialize sum = 0 and count = 0.
 * 4. Traverse the array.
 * 5. Add the current element to sum.
 * 6. Calculate rem = sum - k.
 * 7. If rem exists in the map:
 *      Add its frequency to count.
 * 8. Update the frequency of the current prefix sum.
 * 9. Return count.
 *
 * TIME COMPLEXITY: O(n) average
 * SPACE COMPLEXITY: O(n)
 *
 * THIS IS THE RECOMMENDED SOLUTION.
 */
