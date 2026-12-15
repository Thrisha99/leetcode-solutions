
# LeetCode 347 – Top K Frequent Elements

**Problem Link:** https://leetcode.com/problems/top-k-frequent-elements/

**Difficulty:** Medium

**Pattern:** Hashing + Sorting / Priority Queue / Bucket Sort

**Topics:** HashMap, ArrayList, Sorting, Comparator, PriorityQueue, Bucket Sort

---

# 1. Problem Statement

Given an integer array nums and an integer k, return the k most frequent elements.

The answer can be returned in any order.

### Example 1

Input: nums = [1,1,1,2,2,3], k = 2

Output: [1,2]

Explanation:

- Number 1 occurs 3 times.
- Number 2 occurs 2 times.
- Number 3 occurs 1 time.

The two most frequent elements are 1 and 2.

### Example 2

Input: nums = [1], k = 1

Output: [1]

---

# 2. Pattern Identification

**Pattern: HashMap + Frequency-Based Processing**

This problem requires identifying the frequency of every unique number and then selecting the k numbers with the highest frequencies.

A HashMap is useful because it stores each unique number along with its frequency.

After building the frequency map, we can use three approaches:

1. HashMap + Sorting.
2. HashMap + Min Heap.
3. HashMap + Bucket Sort.

### Overall Logic

Input Array
    |
    v
Count Frequencies
    |
    v
Build HashMap
    |
    v
Find k Highest Frequencies
    |
    +-----------------------+
    |           |           |
    v           v           v
  Sorting    Min Heap    Bucket Sort
    |           |           |
    +-----------+-----------+
                |
                v
           Result Array

---

# 3. Steps to Approach the Problem

### Step 1: Understand the input

Identify:

- Total number of elements.
- Unique numbers.
- Frequency of each number.
- Required number of elements k.

### Step 2: Build the frequency map

Store every number as a key and its occurrence count as the value.

For every element:

- Check whether it already exists.
- If it exists, increase its frequency by one.
- If it does not exist, initialize its frequency to one.

### Step 3: Identify the k highest frequencies

Choose one of the following:

- Sort unique numbers according to their frequencies.
- Maintain a Min Heap containing only k elements.
- Use frequency-based buckets and traverse them backwards.

### Step 4: Store the answer

Create a result array of size k and store the selected numbers.

### Step 5: Return the result

Return the k most frequent elements.

---

# 4. Java Concepts Required

## 4.1 HashMap

A HashMap stores information in key-value pairs.

For this problem:

- Key represents the number.
- Value represents its frequency.

Example:

Map:

{1=4, 2=4, 3=2}

Meaning:

- 1 appears four times.
- 2 appears four times.
- 3 appears two times.

## 4.2 getOrDefault()

This method checks whether a key exists in the HashMap.

If the key exists, it returns the existing value.

If the key does not exist, it returns the specified default value.

For frequency counting, the default value is zero.

This allows us to increase the frequency without writing a separate condition for new and existing numbers.

## 4.3 keySet()

Returns all unique keys present in the HashMap.

For example, if the map contains:

{1=4, 2=4, 3=2}

The key set contains:

[1, 2, 3]

The order is not guaranteed.

## 4.4 ArrayList

An ArrayList stores the unique numbers obtained from the HashMap.

It allows us to sort the numbers according to their frequencies.

## 4.5 Comparator

A Comparator defines how two elements should be compared.

For this problem, the comparator uses the frequencies stored in the HashMap.

Descending frequency order means:

- Higher frequency comes first.
- Lower frequency comes later.

## 4.6 PriorityQueue

PriorityQueue implements a heap.

A Min Heap gives priority to the element with the smallest frequency.

This is useful because whenever the heap contains more than k elements, we can remove the least frequent one.

## 4.7 Bucket Array

A bucket array contains lists.

Each bucket index represents a frequency.

For example:

- Index 1 stores numbers with frequency 1.
- Index 2 stores numbers with frequency 2.
- Index 3 stores numbers with frequency 3.

Multiple numbers can belong to the same frequency bucket.

---

# 5. APPROACH 1 – HASHMAP + SORTING

## Logic

This approach first counts the frequency of each number and then sorts all unique numbers based on their frequencies.

### Steps

1. Create a HashMap.
2. Count the frequency of every number.
3. Extract all unique numbers from the HashMap.
4. Convert the unique numbers into an ArrayList.
5. Sort the ArrayList in descending order of frequency.
6. Create a result array of size k.
7. Copy the first k elements into the result array.
8. Return the result.

## Detailed Dry Run

### Input

nums = [1,2,1,2,1,2,3,1,3,2]

k = 2

### Step 1: Initialize the HashMap

Initially, the HashMap is empty.

Map = {}

### Step 2: Count frequencies

We process every element from left to right.

| Iteration | Index | Current number | Previous frequency | Updated frequency | Map after update |
|---|---:|---:|---:|---:|---|
| 1 | 0 | 1 | 0 | 1 | {1=1} |
| 2 | 1 | 2 | 0 | 1 | {1=1, 2=1} |
| 3 | 2 | 1 | 1 | 2 | {1=2, 2=1} |
| 4 | 3 | 2 | 1 | 2 | {1=2, 2=2} |
| 5 | 4 | 1 | 2 | 3 | {1=3, 2=2} |
| 6 | 5 | 2 | 2 | 3 | {1=3, 2=3} |
| 7 | 6 | 3 | 0 | 1 | {1=3, 2=3, 3=1} |
| 8 | 7 | 1 | 3 | 4 | {1=4, 2=3, 3=1} |
| 9 | 8 | 3 | 1 | 2 | {1=4, 2=3, 3=2} |
| 10 | 9 | 2 | 3 | 4 | {1=4, 2=4, 3=2} |

### Detailed explanation of selected iterations

**Iteration 1**

- Current number is 1.
- Number 1 does not exist in the map.
- Its previous frequency is zero.
- Increase the frequency to one.
- Store 1 with frequency 1.

Map becomes:

{1=1}

**Iteration 3**

- Current number is 1.
- Number 1 already exists.
- Its previous frequency is one.
- Increase the frequency to two.

Map becomes:

{1=2, 2=1}

**Iteration 8**

- Current number is 1.
- Its previous frequency is three.
- Increase the frequency to four.

Map becomes:

{1=4, 2=3, 3=1}

**Iteration 10**

- Current number is 2.
- Its previous frequency is three.
- Increase the frequency to four.

Final map:

{1=4, 2=4, 3=2}

### Step 3: Convert keys into a list

The HashMap contains three unique numbers:

1, 2, 3

The ArrayList contains all three numbers.

One possible initial list is:

[1, 2, 3]

The order is not guaranteed because HashMap does not maintain a predictable iteration order.

### Step 4: Sort according to frequency

Frequency table:

| Number | Frequency |
|---|---:|
| 1 | 4 |
| 2 | 4 |
| 3 | 2 |

Sorting is performed in descending order of frequency.

The numbers with frequency four must come before the number with frequency two.

One possible sorted list:

[1, 2, 3]

Another valid order:

[2, 1, 3]

Numbers 1 and 2 have equal frequencies, so their relative order is not guaranteed.

### Step 5: Create the result array

Since k = 2, the result array has two positions.

Initial state:

| Index | Value |
|---|---:|
| 0 | 0 |
| 1 | 0 |

### Step 6: Copy the first k elements

**Iteration 1**

- Current index is 0.
- Take the element at list position 0.
- The number is 1.
- Store it at result position 0.

Result:

[1, 0]

**Iteration 2**

- Current index is 1.
- Take the element at list position 1.
- The number is 2.
- Store it at result position 1.

Result:

[1, 2]

### Final Output

[1, 2]

---

# 6. APPROACH 2 – HASHMAP + MIN HEAP

## Logic

A Min Heap keeps the least frequent element at the top.

We maintain a heap of maximum size k.

Whenever the heap size exceeds k, the least frequent element is removed.

After processing every unique number, the heap contains the k most frequent elements.

### Steps

1. Create a HashMap.
2. Count the frequency of every number.
3. Create a Min Heap using PriorityQueue.
4. Configure the heap to compare numbers using their frequencies.
5. Insert each unique number into the heap.
6. Check the heap size after every insertion.
7. If the size exceeds k, remove the least frequent number.
8. Create a result array.
9. Extract the remaining heap elements.
10. Return the result.

## Detailed Dry Run

### Input

nums = [1,2,1,2,1,2,3,1,3,2]

k = 2

### Step 1: Build the frequency map

After processing all elements:

| Number | Frequency |
|---|---:|
| 1 | 4 |
| 2 | 4 |
| 3 | 2 |

Map:

{1=4, 2=4, 3=2}

### Step 2: Initialize the Min Heap

Initially, the heap is empty.

Heap = []

The heap uses frequency to decide which element should be removed first.

The smallest frequency has the highest removal priority.

### Step 3: Insert unique numbers

Assume the insertion order is 1, 2, 3.

**Iteration 1 – Insert number 1**

- Number = 1.
- Frequency = 4.
- Insert 1 into the heap.
- Heap size becomes 1.
- Since 1 is not greater than k = 2, do not remove anything.

Heap:

[1]

**Iteration 2 – Insert number 2**

- Number = 2.
- Frequency = 4.
- Insert 2.
- Heap size becomes 2.
- Since the heap size is equal to k, keep both elements.

Heap contains:

[1, 2]

**Iteration 3 – Insert number 3**

- Number = 3.
- Frequency = 2.
- Insert 3.
- Heap size becomes 3.
- Since 3 is greater than k = 2, remove the least frequent element.

Number 3 has frequency 2, which is lower than the frequencies of 1 and 2.

Therefore, number 3 is removed.

Remaining heap:

[1, 2]

### Iteration Summary

| Iteration | Inserted number | Frequency | Heap size | Action |
|---|---:|---:|---:|---|
| 1 | 1 | 4 | 1 | Keep |
| 2 | 2 | 4 | 2 | Keep |
| 3 | 3 | 2 | 3 | Remove least frequent element |

### Step 4: Create the result array

Since k = 2, create an array with two positions.

Initial result:

[0, 0]

### Step 5: Extract heap elements

The remaining heap contains numbers 1 and 2.

Extract both elements and store them in the result array.

Final result contains:

[1, 2]

### Final Output

[1, 2]

**Important:** When frequencies are equal, heap ordering is not guaranteed. The output can contain the same correct elements in a different order.

---

# 7. APPROACH 3 – HASHMAP + BUCKET SORT

## Logic

Bucket Sort avoids sorting all unique numbers.

Instead, it uses the frequency of a number as its bucket index.

For example:

- Number 1 has frequency 4.
- Number 2 has frequency 4.
- Number 3 has frequency 2.

Therefore:

- Bucket 4 contains numbers 1 and 2.
- Bucket 2 contains number 3.

We traverse the bucket array from the highest index to the lowest index.

This allows us to collect the most frequent numbers first.

### Steps

1. Create a HashMap.
2. Count the frequency of every number.
3. Create a bucket array of size nums.length + 1.
4. Each bucket index represents a frequency.
5. Traverse the unique numbers in the HashMap.
6. Find the frequency of each number.
7. If the corresponding bucket is empty, create a new list.
8. Add the number to its frequency bucket.
9. Create a result array of size k.
10. Traverse the bucket array backwards.
11. Skip buckets containing null.
12. For every number in a non-empty bucket, add it to the result.
13. Increase the result index after every insertion.
14. Stop immediately when the result index becomes equal to k.
15. Return the result.

---

# 8. COMPLETE DETAILED DRY RUN – BUCKET SORT

This dry run follows every important operation in the exact Bucket Sort implementation.

### Input

nums = [1,2,1,2,1,2,3,1,3,2]

k = 2

We will track three data structures:

1. HashMap – stores frequencies.
2. Bucket Array – stores numbers according to frequency.
3. Result Array – stores the top k frequent numbers.

---

## PART A – BUILD THE HASHMAP

### Initial state

The HashMap is empty.

Map = {}

### Process each input element

| Iteration | Index | nums[index] | Previous frequency | New frequency | Map after update |
|---|---:|---:|---:|---:|---|
| 1 | 0 | 1 | 0 | 1 | {1=1} |
| 2 | 1 | 2 | 0 | 1 | {1=1, 2=1} |
| 3 | 2 | 1 | 1 | 2 | {1=2, 2=1} |
| 4 | 3 | 2 | 1 | 2 | {1=2, 2=2} |
| 5 | 4 | 1 | 2 | 3 | {1=3, 2=2} |
| 6 | 5 | 2 | 2 | 3 | {1=3, 2=3} |
| 7 | 6 | 3 | 0 | 1 | {1=3, 2=3, 3=1} |
| 8 | 7 | 1 | 3 | 4 | {1=4, 2=3, 3=1} |
| 9 | 8 | 3 | 1 | 2 | {1=4, 2=3, 3=2} |
| 10 | 9 | 2 | 3 | 4 | {1=4, 2=4, 3=2} |

### Final HashMap

| Key | Value |
|---|---:|
| 1 | 4 |
| 2 | 4 |
| 3 | 2 |

Final state:

{1=4, 2=4, 3=2}

---

## PART B – CREATE THE BUCKET ARRAY

The input array contains 10 elements.

The bucket array has 11 positions because its size is the input length plus one.

Valid indices:

0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10

Why 11 positions?

The maximum possible frequency of an element is 10, because the input contains 10 elements.

We need index 10 to be available.

### Initial Bucket State

| Index | Content |
|---:|---|
| 0 | null |
| 1 | null |
| 2 | null |
| 3 | null |
| 4 | null |
| 5 | null |
| 6 | null |
| 7 | null |
| 8 | null |
| 9 | null |
| 10 | null |

Every position initially contains null.

---

## PART C – INSERT NUMBERS INTO BUCKETS

The HashMap contains three unique numbers:

1, 2, 3

We process these unique numbers one by one.

### Iteration 1 – Number 1

Current number:

n = 1

Find its frequency:

freq = 4

Check bucket index 4.

Initially, bucket 4 is null.

Therefore:

1. Create a new ArrayList at bucket 4.
2. Add number 1 to that list.

After insertion:

Bucket 4 = [1]

| Index | Content |
|---:|---|
| 2 | null |
| 3 | null |
| 4 | [1] |
| 5 | null |

All other positions remain null.

### Iteration 2 – Number 2

Current number:

n = 2

Its frequency:

freq = 4

Check bucket index 4.

Bucket 4 is not null because it was already created during the previous iteration.

Therefore:

1. Do not create another list.
2. Add number 2 to the existing list.

After insertion:

Bucket 4 = [1, 2]

| Index | Content |
|---:|---|
| 2 | null |
| 3 | null |
| 4 | [1, 2] |
| 5 | null |

All other positions remain null.

### Iteration 3 – Number 3

Current number:

n = 3

Its frequency:

freq = 2

Check bucket index 2.

Bucket 2 is null.

Therefore:

1. Create a new ArrayList at bucket 2.
2. Add number 3 to that list.

After insertion:

Bucket 2 = [3]

### Complete Bucket Insertion Table

| Iteration | Number | Frequency | Bucket before insertion | Operation | Bucket after insertion |
|---|---:|---:|---|---|---|
| 1 | 1 | 4 | null | Create list and add 1 | [1] |
| 2 | 2 | 4 | [1] | Add 2 to existing list | [1, 2] |
| 3 | 3 | 2 | null | Create list and add 3 | [3] |

### Final Bucket Array

| Index | Frequency represented | Stored numbers |
|---:|---:|---|
| 0 | 0 | null |
| 1 | 1 | null |
| 2 | 2 | [3] |
| 3 | 3 | null |
| 4 | 4 | [1, 2] |
| 5 | 5 | null |
| 6 | 6 | null |
| 7 | 7 | null |
| 8 | 8 | null |
| 9 | 9 | null |
| 10 | 10 | null |

Visual representation:

| Bucket Index | Stored Elements |
|---:|---|
| 10 | Empty |
| 9 | Empty |
| 8 | Empty |
| 7 | Empty |
| 6 | Empty |
| 5 | Empty |
| 4 | 1, 2 |
| 3 | Empty |
| 2 | 3 |
| 1 | Empty |
| 0 | Empty |

**Important concept:**

Bucket index represents frequency, not the actual number.

- Number 1 is stored at index 4 because its frequency is 4.
- Number 2 is stored at index 4 because its frequency is 4.
- Number 3 is stored at index 2 because its frequency is 2.

Multiple numbers can exist inside one bucket.

---

## PART D – CREATE THE RESULT ARRAY

The value of k is 2.

Therefore, the result array contains two positions.

Initial state:

| Index | Value |
|---:|---:|
| 0 | 0 |
| 1 | 0 |

The result index is initialized to zero.

Meaning:

The first selected number will be stored at position zero.

---

## PART E – TRAVERSE THE BUCKET ARRAY

We start from the last bucket index and move backwards.

The bucket array has length 11.

Therefore, the initial traversal index is 10.

Traversal order:

10 → 9 → 8 → 7 → 6 → 5 → 4 → 3 → 2 → 1 → 0

Why backwards?

Because higher bucket indices represent higher frequencies.

We need the highest-frequency elements first.

### Outer Loop – Every Iteration

| Iteration | Bucket index | Bucket content | Is it null? | Action |
|---:|---:|---|---|---|
| 1 | 10 | null | Yes | Skip |
| 2 | 9 | null | Yes | Skip |
| 3 | 8 | null | Yes | Skip |
| 4 | 7 | null | Yes | Skip |
| 5 | 6 | null | Yes | Skip |
| 6 | 5 | null | Yes | Skip |
| 7 | 4 | [1, 2] | No | Enter inner loop |

We reach bucket index 4.

It contains:

[1, 2]

Since this bucket is not null, we process its elements.

---

## PART F – INNER LOOP AND RESULT ARRAY

### Inner Iteration 1 – Number 1

Current number:

n = 1

Current result index:

index = 0

The number is stored at result position zero.

Result becomes:

[1, 0]

Next, increase the result index.

New index:

1

Check whether the result index equals k.

1 is not equal to 2.

Therefore, continue to the next element in the same bucket.

### Inner Iteration 2 – Number 2

Current number:

n = 2

Current result index:

index = 1

The number is stored at result position one.

Result becomes:

[1, 2]

Next, increase the result index.

New index:

2

Check whether the result index equals k.

2 is equal to 2.

Therefore, return the result array immediately.

The algorithm stops here.

It does not continue to bucket indices 3, 2, 1 or 0.

### Result Array – Complete State

| Operation | index before insertion | Number inserted | Result array | index after insertion |
|---|---:|---:|---|---:|
| Initial | 0 | - | [0, 0] | 0 |
| First insertion | 0 | 1 | [1, 0] | 1 |
| Second insertion | 1 | 2 | [1, 2] | 2 |

Since index equals k, the result is returned.

### Final Output

[1, 2]

---

# 9. COMPLETE EXECUTION SUMMARY

This table connects all three data structures.

| Stage | HashMap | Bucket Array | Result Array |
|---|---|---|---|
| Initial | {} | Not created | Not created |
| After frequency counting | {1=4, 2=4, 3=2} | Not created | Not created |
| Bucket initialization | Same | All positions null | Not created |
| Insert number 1 | Same | Bucket 4 = [1] | Not created |
| Insert number 2 | Same | Bucket 4 = [1,2] | Not created |
| Insert number 3 | Same | Bucket 2 = [3] | Not created |
| Result initialization | Same | Same | [0,0] |
| First insertion | Same | Same | [1,0] |
| Second insertion | Same | Same | [1,2] |
| Return | Same | Same | [1,2] |

---

# 10. COMPLEXITY ANALYSIS

Let:

- n = total number of elements in the input array.
- m = number of distinct elements.
- k = number of required frequent elements.

## Approach 1 – HashMap + Sorting

### Time Complexity

1. Frequency counting: O(n).
   - Every input element is processed once.
   - Average HashMap insertion and lookup take O(1).

2. Creating the unique-number list: O(m).
   - Every distinct key is copied once.

3. Sorting: O(m log m).
   - We sort only the distinct numbers, not the entire input array.

4. Creating the result: O(k).
   - We copy k elements.

Total:

O(n + m log m + k)

Since k is at most m, this simplifies to:

**O(n + m log m)**

### Space Complexity

- HashMap stores m distinct elements: O(m).
- ArrayList stores m unique numbers: O(m).
- Result array stores k numbers: O(k).

Total auxiliary space:

**O(m)**

because k is at most m.

## Approach 2 – HashMap + Min Heap

### Time Complexity

1. Frequency counting: O(n).
2. Heap insertion and removal: O(m log k).
3. Extracting k elements: O(k log k).

Total:

O(n + m log k + k log k)

This simplifies to:

**O(n + m log k)**

for the usual k ≥ 2 case. For k = 1, the heap processing remains linear in m.

### Space Complexity

- HashMap: O(m).
- Min Heap: O(k).
- Result array: O(k).

Total:

**O(m + k)**

## Approach 3 – HashMap + Bucket Sort

### Time Complexity

1. Frequency counting: O(n).
   - Every input element is processed once.

2. Bucket array initialization: O(n).
   - We create n + 1 bucket positions.

3. Inserting numbers into buckets: O(m).
   - Every unique number is processed once.

4. Traversing buckets: O(n + m).
   - We may inspect all n + 1 bucket positions.
   - Each unique number can be visited at most once.

Total:

O(n + m)

Since m is at most n:

**O(n)**

### Space Complexity

- HashMap: O(m).
- Bucket array: O(n) positions.
- Lists inside buckets: O(m) stored numbers.
- Result array: O(k).

Total:

**O(n)**

---

# 11. APPROACH COMPARISON

| Approach | Time Complexity | Space Complexity | Main Idea |
|---|---|---|---|
| HashMap + Sorting | O(n + m log m) | O(m) | Sort unique numbers by frequency |
| HashMap + Min Heap | O(n + m log k) | O(m + k) | Keep only k most frequent numbers |
| HashMap + Bucket Sort | O(n) | O(n) | Use frequency as bucket index |

### Which approach is best?

**HashMap + Sorting**
- Easy to understand.
- Good for learning frequency-based sorting.
- Sorts all distinct elements.

**HashMap + Min Heap**
- Useful when k is much smaller than the number of distinct elements.
- Maintains only k elements in the heap.

**HashMap + Bucket Sort**
- Linear time complexity.
- Avoids sorting and heap operations.
- Best asymptotic time complexity for this problem.

---

# 12. COMMON MISTAKES

1. Forgetting to count frequencies before finding the top k elements.
2. Confusing the number with its frequency.
3. Using the number itself as the bucket index.
4. Forgetting to initialize a bucket list before adding an element.
5. Assuming every bucket contains a list instead of null.
6. Traversing buckets from lowest frequency to highest frequency.
7. Forgetting to increase the result index.
8. Forgetting to stop after collecting k elements.
9. Assuming HashMap maintains a fixed iteration order.
10. Assuming equal-frequency elements have a guaranteed order.
11. Forgetting to remove the least frequent element when the Min Heap exceeds k.

---

# 13. EDGE CASES

| Input | k | Expected result |
|---|---:|---|
| [1] | 1 | [1] |
| [1,1,1,2,2,3] | 2 | [1,2] |
| [1,2,3,4] | 2 | Any two elements |
| [5,5,5,5] | 1 | [5] |
| [1,1,2,2,3,3] | 2 | Any two of 1, 2, 3 |
| [1,2,1,2,1,2,3,1,3,2] | 2 | [1,2] |

When several elements share the same frequency, any valid selection among tied elements is acceptable if the tie occurs at the cutoff.

---

# 14. INTERVIEW EXPLANATION

"I first count the frequency of every number using a HashMap.

After obtaining the frequency map, I can identify the k most frequent elements using sorting, a Min Heap, or Bucket Sort.

In the sorting approach, I sort all unique numbers according to their frequencies in descending order and select the first k elements.

In the Min Heap approach, I maintain a heap of size k and remove the least frequent element whenever the heap size exceeds k.

In the Bucket Sort approach, I create an array of lists where each index represents a frequency. I place each number into its corresponding frequency bucket and traverse the buckets backwards to collect the k most frequent elements.

The Bucket Sort approach takes O(n) time and O(n) auxiliary space."

---

# 15. QUICK REVISION

1. HashMap stores number → frequency.
2. getOrDefault() retrieves existing frequency or zero.
3. keySet() gives unique numbers.
4. Sorting arranges numbers by frequency.
5. Min Heap removes the least frequent number.
6. Bucket index represents frequency.
7. Multiple numbers can share one frequency bucket.
8. Traverse buckets backwards.
9. Result array stores the actual numbers.
10. Stop when the result contains k elements.

### Most Important Concept

**Bucket index = Frequency**

**Bucket content = Actual number**

**Result array = Top k frequent numbers**

---

# 16. REVISION CHECKLIST

- [ ] Understand the problem statement.
- [ ] Understand HashMap frequency counting.
- [ ] Understand getOrDefault().
- [ ] Understand keySet().
- [ ] Understand HashMap + Sorting.
- [ ] Understand Comparator.
- [ ] Understand PriorityQueue and Min Heap.
- [ ] Understand bucket array initialization.
- [ ] Understand why bucket size is n + 1.
- [ ] Understand why frequency is the bucket index.
- [ ] Understand why multiple numbers can share one bucket.
- [ ] Understand reverse traversal.
- [ ] Understand result array and index.
- [ ] Reproduce the complete dry run independently.
- [ ] Write all three approaches without looking at notes.

---

# 17. GIT COMMANDS

Check current status:

    git status

Add the problem folder:

    git add Arrays/Hashing/TopKFrequentElements/

Commit:

    git commit -m "Add Top K Frequent Elements with three approaches"

Push to GitHub:

    git push origin main

---

# FINAL STATUS

- [ ] Java file added.
- [ ] Markdown explanation added.
- [ ] Sorting approach understood.
- [ ] Min Heap approach understood.
- [ ] Bucket Sort approach understood.
- [ ] Complete dry run revised.
- [ ] Complexity analysis revised.
- [ ] Problem independently practised.
- [ ] Changes pushed to GitHub.
\







## Dry Run – HashMap + Sorting

**Input:**
- nums = [1,2,1,2,1,2,3,1,3,2]
- k = 2

**Expected Output:** [1,2]

### Step 1: Create HashMap

Map<Integer,Integer> count = new HashMap<>();

- Key represents the number.
- Value represents its frequency.

Initially: {}

### Step 2: Count frequencies

for(int n : nums) {
    count.put(n, count.getOrDefault(n, 0) + 1);
}

`getOrDefault(n, 0)` returns the existing frequency if the number is present. Otherwise, it returns 0.

| Iteration | n | Previous frequency | Updated frequency | HashMap |
|---|---:|---:|---:|---|
| 1 | 1 | 0 | 1 | {1=1} |
| 2 | 2 | 0 | 1 | {1=1, 2=1} |
| 3 | 1 | 1 | 2 | {1=2, 2=1} |
| 4 | 2 | 1 | 2 | {1=2, 2=2} |
| 5 | 1 | 2 | 3 | {1=3, 2=2} |
| 6 | 2 | 2 | 3 | {1=3, 2=3} |
| 7 | 3 | 0 | 1 | {1=3, 2=3, 3=1} |
| 8 | 1 | 3 | 4 | {1=4, 2=3, 3=1} |
| 9 | 3 | 1 | 2 | {1=4, 2=3, 3=2} |
| 10 | 2 | 3 | 4 | {1=4, 2=4, 3=2} |

Final HashMap:

| Number | Frequency |
|---|---:|
| 1 | 4 |
| 2 | 4 |
| 3 | 2 |

### Step 3: Convert HashMap keys into a List

List<Integer> list = new ArrayList<>(count.keySet());

- `count.keySet()` retrieves all unique numbers.
- `ArrayList` stores those numbers in a List.
- Frequencies are still stored separately in the HashMap.

Before sorting: [1, 2, 3]

Note: HashMap does not guarantee key order.

### Step 4: Sort List by frequency

list.sort((a,b) -> count.get(b) - count.get(a));

- a represents the first number being compared.
- b represents the second number being compared.
- count.get(a) retrieves the frequency of a.
- count.get(b) retrieves the frequency of b.

The comparator sorts in descending frequency order.

| Comparison | Frequency of a | Frequency of b | Result |
|---|---:|---:|---:|
| a=1, b=2 | 4 | 4 | 0 |
| a=1, b=3 | 4 | 2 | -2 |
| a=2, b=3 | 4 | 2 | -2 |

Comparator meaning:
- Negative: b comes before a.
- Positive: a comes before b.
- Zero: Both have equal frequency.

After sorting: [1, 2, 3]

Numbers 1 and 2 have equal frequency, so either order is valid.

### Step 5: Create result array

int[] result = new int[k];

Since k = 2:

Initial result = [0, 0]

### Step 6: Copy first k elements

for(int i = 0; i < k; i++) {
    result[i] = list.get(i);
}

| Iteration | i | list.get(i) | Result |
|---|---:|---:|---|
| 1 | 0 | 1 | [1, 0] |
| 2 | 1 | 2 | [1, 2] |

The loop stops when i becomes 2 because i < k is false.

### Step 7: Return result

return result;

**Final Output:** [1, 2]

### Final Execution Flow

Input Array
→ HashMap frequency counting
→ Convert unique keys into List
→ Sort List by descending frequency
→ Copy first k elements
→ Return result

**Time Complexity:** O(n + m log m)
- O(n) to count frequencies.
- O(m) to create the List.
- O(m log m) to sort the List.

**Space Complexity:** O(m)
- HashMap stores m unique numbers.
- List stores m unique numbers.
- Result array stores k numbers.

Here, n = number of elements and m = number of distinct elements.
