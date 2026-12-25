
/*
============================================================
LEETCODE 704: BINARY SEARCH
============================================================

Problem Link:
https://leetcode.com/problems/binary-search/

Topic:
Searching -> Binary Search

Difficulty:
Easy

============================================================
1. PROBLEM STATEMENT
============================================================

Given an array of integers nums sorted in ascending order
and an integer target, return the index of target if it
exists in nums.

If target does not exist, return -1.

IMPORTANT:
- Array is sorted in ascending order.
- Elements are distinct.
- Return the INDEX, not the element itself.

============================================================
2. INPUT AND OUTPUT
============================================================

Example 1:
Input:
nums = [-1, 0, 3, 5, 9, 12]
target = 9

Output:
4

Explanation:
9 is present at index 4.

Example 2:
Input:
nums = [-1, 0, 3, 5, 9, 12]
target = 2

Output:
-1

Explanation:
2 is not present in the array.

============================================================
3. EDGE CASES
============================================================

1. Target is at the first index.
   nums = [2, 5, 8, 12], target = 2
   Output = 0

2. Target is at the last index.
   nums = [2, 5, 8, 12], target = 12
   Output = 3

3. Target is in the middle.
   nums = [2, 5, 8, 12, 16], target = 8
   Output = 2

4. Target is smaller than every element.
   nums = [3, 5, 8, 12], target = 1
   Output = -1

5. Target is greater than every element.
   nums = [3, 5, 8, 12], target = 20
   Output = -1

6. Single-element array: target exists.
   nums = [5], target = 5
   Output = 0

7. Single-element array: target does not exist.
   nums = [5], target = 8
   Output = -1

============================================================
4. APPROACH 1: LINEAR SEARCH (BRUTE FORCE)
============================================================

LOGIC:
- Start from the first element.
- Compare each element with target.
- If equal, return its index.
- If the entire array is traversed without finding
  target, return -1.

PSEUDOCODE:

1. Start from index 0.
2. Traverse the array until the last element.
3. Check whether nums[i] == target.
4. If equal, return i.
5. If no match is found, return -1.

JAVA CODE:

public int linearSearch(int[] nums, int target) {

    for (int i = 0; i < nums.length; i++) {

        if (nums[i] == target) {
            return i;
        }
    }

    return -1;
}

TIME COMPLEXITY:
- Best Case: O(1)
  Target is found at the first index.

- Average Case: O(n)
  May need to check approximately half the elements.

- Worst Case: O(n)
  Target is at the last index or not present.

SPACE COMPLEXITY:
O(1)
Only a loop variable is used.

DISADVANTAGE:
Does not take advantage of the sorted property
of the array.

============================================================
5. APPROACH 2: BINARY SEARCH (ITERATIVE / OPTIMAL)
============================================================

LOGIC:
- Use two pointers: low and high.
- Calculate the middle index.
- Compare the middle element with target.
- If equal, return the middle index.
- If target is smaller, search the left half.
- If target is greater, search the right half.
- Repeat until the target is found or the search
  range becomes empty.

VARIABLES:

low:
Starting index of the current search range.

high:
Ending index of the current search range.

mid:
Middle index of the current search range.

PSEUDOCODE:

1. Initialize low = 0.
2. Initialize high = nums.length - 1.
3. Repeat while low <= high:
   a. Calculate mid = low + (high - low) / 2.
   b. If nums[mid] == target:
      Return mid.
   c. If target < nums[mid]:
      Update high = mid - 1.
   d. Otherwise:
      Update low = mid + 1.
4. If the loop ends, return -1.

JAVA CODE:

public int search(int[] nums, int target) {

    int low = 0;
    int high = nums.length - 1;

    while (low <= high) {

        int mid = low + (high - low) / 2;

        if (target > nums[mid]) {

            low = mid + 1;

        }
        else if (target < nums[mid]) {

            high = mid - 1;

        }
        else {

            return mid;
        }
    }

    return -1;
}

TIME COMPLEXITY:

- Best Case: O(1)
  Target is found at the first middle element.

- Average Case: O(log n)
  Search space is divided approximately in half
  after every iteration.

- Worst Case: O(log n)
  The algorithm keeps dividing the search range
  until the target is found or the range becomes empty.

SPACE COMPLEXITY:
O(1)

Only low, high and mid variables are used.
No additional data structure is required.

WHY USE THIS MID FORMULA?

mid = low + (high - low) / 2;

It avoids potential integer overflow that can occur
with (low + high) / 2 when the indices are very large.

============================================================
6. APPROACH 3: BINARY SEARCH (RECURSIVE)
============================================================

LOGIC:
- Use recursion instead of a while loop.
- Find the middle element.
- Compare it with target.
- Search the appropriate half by calling the
  same method recursively.
- Stop when the target is found or the search
  boundaries cross.

PSEUDOCODE:

1. If low > high:
   Return -1.

2. Calculate mid.

3. If nums[mid] == target:
   Return mid.

4. If target < nums[mid]:
   Recursively search from low to mid - 1.

5. Otherwise:
   Recursively search from mid + 1 to high.

JAVA CODE:

public int recursiveSearch(
    int[] nums, int target, int low, int high) {

    if (low > high) {
        return -1;
    }

    int mid = low + (high - low) / 2;

    if (nums[mid] == target) {
        return mid;
    }

    if (target < nums[mid]) {

        return recursiveSearch(
            nums, target, low, mid - 1);

    }

    return recursiveSearch(
        nums, target, mid + 1, high);
}

TIME COMPLEXITY:

- Best Case: O(1)
- Average Case: O(log n)
- Worst Case: O(log n)

SPACE COMPLEXITY:
O(log n)

Reason:
Each recursive call creates a stack frame.
The maximum recursion depth is proportional
to the number of times the search space is halved.

============================================================
7. APPROACH COMPARISON
============================================================

Approach              Time       Space
------------------------------------------------
Linear Search         O(n)       O(1)
Binary Search         O(log n)   O(1)
Recursive Binary      O(log n)   O(log n)

BEST APPROACH:
Iterative Binary Search.

WHY?
- Uses the sorted property of the array.
- Eliminates half of the search space per iteration.
- Requires constant extra space.
- Avoids recursive function calls.

============================================================
8. IMPORTANT BINARY SEARCH RULES
============================================================

1. Always initialize:
   low = 0
   high = nums.length - 1

2. Use:
   while (low <= high)

   This ensures the final remaining element is checked.

3. If target < nums[mid]:
   high = mid - 1

4. If target > nums[mid]:
   low = mid + 1

5. If target == nums[mid]:
   return mid

6. Always recalculate mid after updating boundaries.

7. Exclude the already-checked middle element
   from the next search range.

8. The array must be sorted for standard Binary Search.

============================================================
9. FINAL COMPLEXITY
============================================================

Optimal Approach: Iterative Binary Search

Time Complexity: O(log n)
Space Complexity: O(1)

============================================================
10. COMMON MISTAKES
============================================================

1. Using low < high instead of low <= high.
   The final remaining element may not be checked.

2. Updating low = mid instead of mid + 1.
   Can cause an infinite loop.

3. Updating high = mid instead of mid - 1.
   Can cause an infinite loop.

4. Forgetting to recalculate mid.
   The algorithm may use an outdated middle index.

5. Returning nums[mid] instead of mid.
   The problem asks for the index.

6. Searching the wrong half.
   Remember the array is sorted in ascending order.

============================================================
11. GIT REVISION CHECKLIST
============================================================

[ ] Understand low, high and mid.
[ ] Explain why the array must be sorted.
[ ] Implement Linear Search independently.
[ ] Implement Iterative Binary Search independently.
[ ] Implement Recursive Binary Search independently.
[ ] Explain O(n) versus O(log n).
[ ] Understand integer overflow in mid calculation.
[ ] Test all edge cases.
[ ] Explain the optimal approach in an interview.

============================================================
*/
class Solution {

    // APPROACH 1: LINEAR SEARCH
    public int linearSearch(int[] nums, int target) {

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == target) {
                return i;
            }
        }

        return -1;
    }

    // APPROACH 2: ITERATIVE BINARY SEARCH
    public int search(int[] nums, int target) {

        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (target > nums[mid]) {
                low = mid + 1;
            }
            else if (target < nums[mid]) {
                high = mid - 1;
            }
            else {
                return mid;
            }
        }

        return -1;
    }

    // APPROACH 3: RECURSIVE BINARY SEARCH
    public int recursiveSearch(
        int[] nums, int target, int low, int high) {

        if (low > high) {
            return -1;
        }

        int mid = low + (high - low) / 2;

        if (nums[mid] == target) {
            return mid;
        }

        if (target < nums[mid]) {
            return recursiveSearch(
                nums, target, low, mid - 1);
        }

        return recursiveSearch(
            nums, target, mid + 1, high);
    }
}
