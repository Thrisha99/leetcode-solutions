
/*
 * LeetCode 347 - Top K Frequent Elements
 *
 * Difficulty: Medium
 *
 * Pattern:
 * Hashing + Sorting
 * Hashing + Priority Queue
 * Hashing + Bucket Sort
 *
 * Problem:
 * Given an integer array nums and an integer k,
 * return the k most frequent elements.
 *
 * Example:
 * Input: nums = [1,2,1,2,1,2,3,1,3,2], k = 2
 * Output: [1,2]
 *
 * Approaches:
 * 1. HashMap + Sorting
 * 2. HashMap + Min Heap
 * 3. HashMap + Bucket Sort
 *
 * Java Concepts:
 * HashMap, getOrDefault(), keySet(), ArrayList,
 * Comparator, PriorityQueue, List Array, Bucket Sort.
 */

import java.util.*;

class Solution {

    /*
     * APPROACH 1: HASHMAP + SORTING
     *
     * Steps:
     * 1. Create a HashMap to store number and frequency.
     * 2. Count the frequency of every number.
     * 3. Convert unique HashMap keys into an ArrayList.
     * 4. Sort the list in descending order of frequency.
     * 5. Create a result array of size k.
     * 6. Copy the first k elements into the result.
     * 7. Return the result.
     *
     * Time: O(n + m log m)
     * Space: O(m)
     */

    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer,Integer> count = new HashMap<>();

        for(int n : nums) {
            count.put(n, count.getOrDefault(n, 0) + 1);
        }

        List<Integer> list = new ArrayList<>(count.keySet());

        list.sort((a,b) -> count.get(b) - count.get(a));

        int[] result = new int[k];

        for(int i = 0; i < k; i++) {
            result[i] = list.get(i);
        }

        return result;
    }


    /*
     * APPROACH 2: HASHMAP + MIN HEAP
     *
     * Steps:
     * 1. Create a HashMap to count frequencies.
     * 2. Create a Min Heap using PriorityQueue.
     * 3. Insert every unique number into the heap.
     * 4. If heap size exceeds k, remove the least frequent number.
     * 5. After processing all unique numbers, the heap contains
     *    the k most frequent elements.
     * 6. Extract the elements into the result array.
     * 7. Return the result.
     *
     * Time: O(n + m log k)
     * Space: O(m + k)
     */

    public int[] topKFrequentHeap(int[] nums, int k) {

        Map<Integer,Integer> count = new HashMap<>();

        for(int n : nums) {
            count.put(n, count.getOrDefault(n, 0) + 1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a,b) -> count.get(a) - count.get(b)
        );

        for(int n : count.keySet()) {

            pq.offer(n);

            if(pq.size() > k) {
                pq.poll();
            }
        }

        int[] result = new int[k];

        for(int i = 0; i < k; i++) {
            result[i] = pq.poll();
        }

        return result;
    }


    /*
     * APPROACH 3: HASHMAP + BUCKET SORT
     *
     * Steps:
     * 1. Create a HashMap to count frequencies.
     * 2. Create a bucket array of size nums.length + 1.
     * 3. Use frequency as the bucket index.
     * 4. Store every number in its corresponding frequency bucket.
     * 5. Traverse the bucket array from highest index to lowest.
     * 6. Add numbers to the result array.
     * 7. Stop when k elements have been collected.
     * 8. Return the result.
     *
     * Time: O(n)
     * Space: O(n)
     */

    public int[] topKFrequentBucket(int[] nums, int k) {

        Map<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        List<Integer>[] bucket = new List[nums.length + 1];

        for(int n : map.keySet()) {

            int freq = map.get(n);

            if(bucket[freq] == null) {
                bucket[freq] = new ArrayList<>();
            }

            bucket[freq].add(n);
        }

        int[] res = new int[k];

        int index = 0;

        for(int i = bucket.length - 1; i >= 0; i--) {

            if(bucket[i] != null) {

                for(int n : bucket[i]) {

                    res[index] = n;
                    index++;

                    if(index == k) {
                        return res;
                    }
                }
            }
        }

        return res;
    }
}
