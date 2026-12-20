
/*
 * LeetCode 11 - Container With Most Water
 *
 * PROBLEM:
 * Given an integer array height, where height[i] represents
 * the height of a vertical line at index i, find two lines
 * that together with the x-axis form a container that holds
 * the maximum amount of water.
 *
 * INPUT:
 * height = [1,8,6,2,5,4,8,3,7]
 *
 * OUTPUT:
 * 49
 *
 * EXPLANATION:
 * Choose height[1] = 8 and height[8] = 7.
 * Width = 8 - 1 = 7
 * Height = min(8,7) = 7
 * Area = 7 * 7 = 49
 *
 * CONSTRAINTS:
 * - 2 <= height.length <= 10^5
 * - 0 <= height[i] <= 10^4
 *
 * EDGE CASES:
 * 1. Minimum array length: [1,1] -> 1
 * 2. All heights equal: [5,5,5] -> 10
 * 3. Increasing heights: [1,2,3,4,5] -> 6
 * 4. Decreasing heights: [5,4,3,2,1] -> 6
 * 5. Contains zero heights: [0,2,0,4] -> 2
 *
 *
 * APPROACH 1: BRUTE FORCE
 *
 * IDEA:
 * Check every possible pair of lines and calculate its area.
 * Keep track of the maximum area.
 *
 * STEPS TO APPROACH THE PROBLEM:
 * 1. Start with the first line.
 * 2. Pair it with every line to its right.
 * 3. Calculate width = j - i.
 * 4. Calculate limiting height = min(height[i], height[j]).
 * 5. Calculate area = width * limiting height.
 * 6. Update maximum area.
 * 7. Repeat for every possible pair.
 * 8. Return maximum area.
 *
 * PSEUDOCODE:
 * maxArea = 0
 *
 * for i = 0 to n-1:
 *     for j = i+1 to n-1:
 *         width = j-i
 *         h = min(height[i], height[j])
 *         area = width*h
 *         maxArea = max(maxArea, area)
 *
 * return maxArea
 *
 * TIME COMPLEXITY:
 * O(n^2) - Two nested loops check all possible pairs.
 *
 * SPACE COMPLEXITY:
 * O(1) - Only a fixed number of variables are used.
 *
 *
 * APPROACH 2: OPTIMAL - TWO POINTERS
 *
 * IDEA:
 * Start with the widest possible container using two pointers.
 * Calculate its area and move the pointer at the shorter line.
 *
 * STEPS TO APPROACH THE PROBLEM:
 * 1. Initialize left = 0 and right = n-1.
 * 2. Initialize maxArea = 0.
 * 3. While left < right:
 *      a. Calculate width = right-left.
 *      b. Find limiting height = min(height[left], height[right]).
 *      c. Calculate area = width * limiting height.
 *      d. Update maxArea.
 *      e. If left height is smaller, move left forward.
 *         Otherwise, move right backward.
 * 4. Return maxArea.
 *
 * PSEUDOCODE:
 * left = 0
 * right = n-1
 * maxArea = 0
 *
 * while left < right:
 *     width = right-left
 *     h = min(height[left], height[right])
 *     area = width*h
 *     maxArea = max(maxArea, area)
 *
 *     if height[left] < height[right]:
 *         left++
 *     else:
 *         right--
 *
 * return maxArea
 *
 * TIME COMPLEXITY:
 * O(n) - At least one pointer moves in every iteration.
 *
 * SPACE COMPLEXITY:
 * O(1) - No additional data structure is required.
 */

class Solution {

    // APPROACH 1: BRUTE FORCE
    public int maxAreaBrute(int[] height) {

        int n = height.length;
        int max = 0;

        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                int width = j - i;
                int h = Math.min(height[i], height[j]);

                int area = h * width;

                max = Math.max(max, area);
            }
        }

        return max;
    }


    // APPROACH 2: OPTIMAL - TWO POINTERS
    public int maxArea(int[] height) {

        int n = height.length - 1;
        int max = 0;

        int l = 0;
        int r = n;

        while (l < r) {

            int w = r - l;
            int h = Math.min(height[l], height[r]);

            int area = h * w;

            max = Math.max(max, area);

            if (height[l] < height[r]) {
                l++;
            } else {
                r--;
            }
        }

        return max;
    }
}
