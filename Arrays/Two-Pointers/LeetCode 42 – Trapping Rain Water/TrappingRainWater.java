
/*
 * LeetCode 42 - Trapping Rain Water
 *
 * PROBLEM:
 * Given an array height representing the elevation map,
 * where the width of each bar is 1, calculate how much
 * rainwater can be trapped between the bars.
 *
 * INPUT:
 * height = [0,1,0,2,1,0,1,3,2,1,2,1]
 *
 * OUTPUT:
 * 6
 *
 * EXPLANATION:
 * A total of 6 units of water can be trapped between
 * the elevation bars.
 *
 * CONSTRAINTS:
 * - 1 <= height.length <= 2 * 10^4
 * - 0 <= height[i] <= 10^5
 *
 * EDGE CASES:
 * 1. Minimum length: [5] -> 0
 * 2. Two elements: [2,1] -> 0
 * 3. No water: [1,2,3,4] -> 0
 * 4. Decreasing heights: [4,3,2,1] -> 0
 * 5. Increasing heights: [1,2,3,4] -> 0
 * 6. Flat heights: [3,3,3,3] -> 0
 * 7. One valley: [3,0,3] -> 3
 * 8. Multiple valleys: [4,2,0,3,2,5] -> 9
 *
 *
 * APPROACH 1: BRUTE FORCE
 *
 * IDEA:
 * For every index, find the maximum height on its left
 * and the maximum height on its right.
 *
 * Water at an index =
 * min(left maximum, right maximum) - current height.
 *
 * STEPS TO APPROACH:
 * 1. Traverse every index.
 * 2. Find the maximum height from index 0 to i.
 * 3. Find the maximum height from index i to n-1.
 * 4. Find the minimum of both maximum heights.
 * 5. Subtract the current height.
 * 6. Add the trapped water to ans.
 * 7. Return ans.
 *
 * PSEUDOCODE:
 * ans = 0
 *
 * for i = 0 to n-1:
 *     leftMax = maximum from 0 to i
 *     rightMax = maximum from i to n-1
 *
 *     water = min(leftMax,rightMax) - height[i]
 *     ans += water
 *
 * return ans
 *
 * TIME COMPLEXITY:
 * O(n^2) - For each index, two scans may take O(n).
 *
 * SPACE COMPLEXITY:
 * O(1) - Only a fixed number of variables are used.
 *
 *
 * APPROACH 2: PREFIX MAXIMUM + SUFFIX MAXIMUM
 *
 * IDEA:
 * Precompute the maximum height on the left and right
 * for every index using two separate arrays.
 *
 * STEPS TO APPROACH:
 * 1. Create leftMax[] and rightMax[] arrays.
 * 2. Set leftMax[0] = height[0].
 * 3. Fill leftMax from left to right.
 * 4. Set rightMax[n-1] = height[n-1].
 * 5. Fill rightMax from right to left.
 * 6. For every index, calculate:
 *    water = min(leftMax[i],rightMax[i]) - height[i]
 * 7. Add the water to ans.
 * 8. Return ans.
 *
 * PSEUDOCODE:
 * leftMax[0] = height[0]
 *
 * for i = 1 to n-1:
 *     leftMax[i] = max(leftMax[i-1],height[i])
 *
 * rightMax[n-1] = height[n-1]
 *
 * for i = n-2 to 0:
 *     rightMax[i] = max(rightMax[i+1],height[i])
 *
 * ans = 0
 *
 * for i = 0 to n-1:
 *     water = min(leftMax[i],rightMax[i]) - height[i]
 *     ans += water
 *
 * return ans
 *
 * TIME COMPLEXITY:
 * O(n) - Three separate traversals of the array.
 *
 * SPACE COMPLEXITY:
 * O(n) - Two additional arrays of size n.
 *
 *
 * APPROACH 3: OPTIMAL - TWO POINTERS
 *
 * IDEA:
 * Instead of storing left and right maximum arrays,
 * maintain the maximum heights using two variables.
 *
 * STEPS TO APPROACH:
 * 1. Initialize l = 0 and r = n-1.
 * 2. Initialize lm = 0 and rm = 0.
 * 3. Initialize ans = 0.
 * 4. While l < r:
 *      a. Update lm = max(lm,height[l]).
 *      b. Update rm = max(rm,height[r]).
 *      c. If lm < rm:
 *           Add lm - height[l] to ans.
 *           Move l forward.
 *         Otherwise:
 *           Add rm - height[r] to ans.
 *           Move r backward.
 * 5. Return ans.
 *
 * PSEUDOCODE:
 * l = 0
 * r = n-1
 * lm = 0
 * rm = 0
 * ans = 0
 *
 * while l < r:
 *     lm = max(lm,height[l])
 *     rm = max(rm,height[r])
 *
 *     if lm < rm:
 *         ans += lm - height[l]
 *         l++
 *     else:
 *         ans += rm - height[r]
 *         r--
 *
 * return ans
 *
 * TIME COMPLEXITY:
 * O(n) - Each pointer moves through the array at most once.
 *
 * SPACE COMPLEXITY:
 * O(1) - Only a fixed number of variables are maintained.
 */

class Solution {

    // APPROACH 1: BRUTE FORCE
    public int trapBrute(int[] height) {

        int n = height.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            int lm = 0;
            int rm = 0;

            // Find maximum height on the left
            for (int j = 0; j <= i; j++) {
                lm = Math.max(lm, height[j]);
            }

            // Find maximum height on the right
            for (int j = i; j < n; j++) {
                rm = Math.max(rm, height[j]);
            }

            int water = Math.min(lm, rm) - height[i];

            ans += water;
        }

        return ans;
    }


    // APPROACH 2: PREFIX MAXIMUM + SUFFIX MAXIMUM
    public int trapPrefixSuffix(int[] height) {

        int n = height.length;

        int[] l = new int[n];
        int[] r = new int[n];

        l[0] = height[0];
        r[n - 1] = height[n - 1];

        // Calculate left maximums
        for (int i = 1; i < n; i++) {
            l[i] = Math.max(l[i - 1], height[i]);
        }

        // Calculate right maximums
        for (int i = n - 2; i >= 0; i--) {
            r[i] = Math.max(r[i + 1], height[i]);
        }

        int ans = 0;

        // Calculate trapped water
        for (int i = 0; i < n; i++) {
            ans += Math.min(l[i], r[i]) - height[i];
        }

        return ans;
    }


    // APPROACH 3: OPTIMAL - TWO POINTERS
    public int trap(int[] height) {

        int n = height.length;

        int l = 0;
        int r = n - 1;

        int lm = 0;
        int rm = 0;

        int ans = 0;

        while (r > l) {

            lm = Math.max(lm, height[l]);
            rm = Math.max(rm, height[r]);

            if (lm < rm) {

                ans += (lm - height[l]);
                l++;

            } else {

                ans += (rm - height[r]);
                r--;
            }
        }

        return ans;
    }
}
