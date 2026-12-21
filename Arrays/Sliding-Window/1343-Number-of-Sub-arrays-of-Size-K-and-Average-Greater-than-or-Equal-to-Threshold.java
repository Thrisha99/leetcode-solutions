/*
 * Problem: 1343. Number of Sub-arrays of Size K and Average Greater than or Equal to Threshold
 * Link: https://leetcode.com/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/
 *
 * Pattern:
 * Sliding Window (Fixed Size)
 *
 * Difficulty:
 * Medium
 *
 * Intuition:
 * Every subarray has the same size (k).
 * Instead of recalculating the sum of each window,
 * update it by adding the new element and removing
 * the outgoing element.
 *
 * Approach:
 * - Calculate the first window sum.
 * - Check if its average satisfies the threshold.
 * - Slide the window across the array.
 * - Update the sum efficiently.
 * - Count every valid window.
 *
 * Algorithm:
 * 1. Compute the first window sum.
 * 2. If sum >= k × threshold, increment count.
 * 3. Slide the window.
 * 4. Update sum.
 * 5. Check the condition.
 * 6. Return count.
 *
 * Time Complexity:
 * O(n)
 *
 * Space Complexity:
 * O(1)
 */
//using fixed size sliding window

class Solution {

    public int numOfSubarrays(int[] arr, int k, int threshold) {

        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        int count = 0;

        if (sum >= k * threshold) {
            count++;
        }

        for (int i = k; i < arr.length; i++) {

            sum += arr[i];
            sum -= arr[i - k];

            if (sum >= k * threshold) {
                count++;
            }

        }
        //other way to avoid using arr[i-k] is to use two pointers gives same result
        // int l=0;
        // for(int i=k;i<arr.length;i++){
        //     sum+=arr[i];
        //     sum-=arr[l];
        //     l++;
        //     if(sum>=k*threshold){
        //         count++;
        //     }
        // }

        return count;
    }


// Another approach using sliding window with two pointers

    public int numOfSubarras(int[] arr, int k, int threshold) {
        int c=0;
        int l=0;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(i-l+1 == k){
                if(sum>=k*threshold){//or(sum/k >= threshold)
                    c++;
                }
                sum-=arr[l];
                l++;
            }
        }
        return c;
    }
}
//for checking the threshold we can use both ways :
      //   sum/k >= threshold ==> sum >= k* threshold