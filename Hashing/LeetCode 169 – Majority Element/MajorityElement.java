
/*
 * LeetCode 169 - Majority Element
 *
 * Problem:
 * Given an integer array nums of size n, return the element
 * that appears more than n / 2 times.
 *
 * LeetCode guarantees that a majority element always exists.
 *
 * Example:
 * Input:  nums = [2,2,1,1,1,2,2]
 * Output: 2
 *
 * =========================================================
 * STEP-BY-STEP APPROACH TO SOLVE THE PROBLEM
 * =========================================================
 *
 * Step 1: Understand the condition.
 *         Majority element means frequency > n / 2.
 *
 * Step 2: Think of the simplest approach.
 *         Count the frequency of every element using nested loops.
 *
 * Step 3: Identify repeated work.
 *         Recounting frequencies is inefficient.
 *
 * Step 4: Improve using a data structure.
 *         Use HashMap to store element -> frequency.
 *
 * Step 5: Look for a mathematical observation.
 *         A majority element appears more than all other
 *         elements combined.
 *
 * Step 6: Use cancellation.
 *         Pair different elements and cancel them.
 *         The majority element survives this process.
 *
 * Step 7: Optimize.
 *         Use Boyer-Moore Voting Algorithm with one candidate
 *         and one count variable.
 *
 * =========================================================
 * APPROACH 1: BRUTE FORCE
 * =========================================================
 *
 * Algorithm:
 * 1. Traverse each element.
 * 2. Count how many times it appears using an inner loop.
 * 3. If frequency > n / 2, return that element.
 *
 * Time Complexity: O(n^2)
 * Space Complexity: O(1)
 *
 * =========================================================
 * APPROACH 2: BETTER - HASHMAP
 * =========================================================
 *
 * Algorithm:
 * 1. Create a HashMap.
 * 2. Traverse the array.
 * 3. Increase the frequency of each element.
 * 4. If its frequency becomes greater than n / 2,
 *    return that element.
 *
 * Time Complexity: O(n) average
 * Space Complexity: O(n)
 *
 * =========================================================
 * APPROACH 3: OPTIMAL - BOYER-MOORE VOTING
 * =========================================================
 *
 * Algorithm:
 * 1. Initialize candidate = 0 and count = 0.
 * 2. Traverse the array.
 * 3. If count == 0, select the current element as candidate.
 * 4. If current element == candidate, increment count.
 * 5. Otherwise, decrement count.
 * 6. Return candidate.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * IMPORTANT:
 * This implementation relies on the LeetCode guarantee
 * that a majority element always exists.
 */

import java.util.HashMap;
import java.util.Map;

class Solution {

    // APPROACH 1: BRUTE FORCE
    public int majorityElementBrute(int[] nums) {

        int n = nums.length;

        for (int i = 0; i < n; i++) {

            int count = 0;

            for (int j = 0; j < n; j++) {

                if (nums[i] == nums[j]) {
                    count++;
                }
            }

            if (count > n / 2) {
                return nums[i];
            }
        }

        return -1;
    }


    // APPROACH 2: BETTER - HASHMAP
    public int majorityElementHashMap(int[] nums) {

        Map<Integer, Integer> map = new HashMap<>();

        int n = nums.length;

        for (int i = 0; i < nums.length; i++) {

            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);

            if (map.get(nums[i]) > n / 2) {
                return nums[i];
            }
        }

        return -1;
    }


    // APPROACH 3: OPTIMAL - BOYER-MOORE VOTING ALGORITHM
    public int majorityElement(int[] nums) {

        int candidate = 0;
        int count = 0;

        for (int i = 0; i < nums.length; i++) {

            if (count == 0) {
                candidate = nums[i];
            }

            if (nums[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }

        return candidate;
    }
}
