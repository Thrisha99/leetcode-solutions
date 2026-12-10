
# LeetCode 169 - Majority Element

## 1. Problem Details

- **LeetCode Number:** 169
- **Problem Name:** Majority Element
- **Difficulty:** Easy
- **Topic:** Arrays
- **Pattern:** Frequency Counting / Hashing / Voting Algorithm
- **Primary Language:** Java

### Problem Statement

Given an array `nums` of size `n`, return the majority element.

The majority element is the element that appears more than `n / 2` times.

LeetCode guarantees that the majority element always exists.

### Example 1

Input:
```text
nums = [3,2,3]
```

Output:
```text
3
```

Explanation:
3 appears 2 times, which is greater than 3 / 2.

### Example 2

Input:
```text
nums = [2,2,1,1,1,2,2]
```

Output:
```text
2
```

Explanation:
2 appears 4 times, which is greater than 7 / 2.

---

## 2. Understanding the Problem

The main condition is:

```text
Frequency of element > n / 2
```

For an array of length 7:

```text
n / 2 = 7 / 2 = 3
```

Therefore, an element must appear at least 4 times.

Important:
- More than n / 2 means strictly greater.
- It does not mean greater than or equal to n / 2.
- We need to return the element, not its frequency.

---

## 3. Pattern Identification

**Primary pattern:** Frequency Counting

**Optimal pattern:** Boyer-Moore Voting Algorithm

How to identify this pattern:

1. The problem asks for an element based on its frequency.
2. The frequency condition is more than half the array.
3. HashMap can count frequencies efficiently.
4. The majority condition provides a mathematical property that allows cancellation.
5. Therefore, Boyer-Moore achieves O(n) time and O(1) space.

---

## 4. Approach 1 – Brute Force

### Logic

For every element, count its occurrences by traversing the entire array.

If its frequency is greater than n / 2, return it.

### Algorithm

1. Start an outer loop to select an element.
2. Initialize count = 0.
3. Use an inner loop to compare it with every array element.
4. Increment count whenever both elements match.
5. Check whether count > n / 2.
6. Return the element if the condition is true.

### Dry Run

Input:

```text
nums = [2, 2, 1, 1, 1, 2, 2]
n = 7
n / 2 = 3
```

| Element selected | Frequency | Majority? |
|---|---:|---|
| 2 | 4 | Yes |
| 2 | 4 | Yes |
| 1 | 3 | No |
| 1 | 3 | No |

Output = 2

### Complexity

- Time: O(n²)
- Auxiliary Space: O(1)

### Limitation

The same frequencies are calculated repeatedly using nested loops.

---

## 5. Approach 2 – Better: HashMap

### Logic

Use a HashMap to store each element and its frequency.

```text
Key   -> Array element
Value -> Frequency
```

### Important Java Concept

`getOrDefault(key, defaultValue)`

Returns the existing value associated with a key. If the key does not exist, it returns the default value.

Example:

```java
map.getOrDefault(2, 0) + 1
```

If 2 is already present with frequency 2:

```text
2 + 1 = 3
```

If 2 is not present:

```text
0 + 1 = 1
```

### Algorithm

1. Create a HashMap.
2. Traverse the array.
3. Update the frequency of the current element.
4. Check whether its frequency is greater than n / 2.
5. If true, return the current element.

### Dry Run

Input:

```text
nums = [2, 2, 1, 1, 1, 2, 2]
```

| Index | Element | HashMap after update | Majority? |
|---:|---:|---|---|
| 0 | 2 | {2=1} | No |
| 1 | 2 | {2=2} | No |
| 2 | 1 | {2=2, 1=1} | No |
| 3 | 1 | {2=2, 1=2} | No |
| 4 | 1 | {2=2, 1=3} | No |
| 5 | 2 | {2=3, 1=3} | No |
| 6 | 2 | {2=4, 1=3} | Yes |

Output:

```text
2
```

### Complexity

- Time: O(n) average
- Auxiliary Space: O(n)

### Common Mistake

Incorrect:

```java
m = map.get(nums[i]);
```

This stores the frequency.

Correct:

```java
m = nums[i];
```

This stores the majority element.

---

## 6. Approach 3 – Optimal: Boyer-Moore Voting Algorithm

### Main Observation

A majority element appears more than all the remaining elements combined.

Therefore, if we pair one occurrence of the majority element with one different element and cancel both, the majority element will still survive.

This is the main idea behind Boyer-Moore Voting.

### Variables

| Variable | Purpose |
|---|---|
| candidate | Current possible majority element |
| count | Current voting balance |

### Algorithm

1. Initialize candidate = 0.
2. Initialize count = 0.
3. Traverse the array.
4. If count == 0, select the current element as candidate.
5. If current element equals candidate, increment count.
6. Otherwise, decrement count.
7. Return candidate.

### Detailed Dry Run

Input:

```text
nums = [2, 2, 1, 1, 1, 2, 2]
```

Initial values:

```text
candidate = 0
count = 0
```

| i | nums[i] | count before | Action | candidate | count after |
|---:|---:|---:|---|---:|---:|
| 0 | 2 | 0 | Select 2, increment | 2 | 1 |
| 1 | 2 | 1 | Same, increment | 2 | 2 |
| 2 | 1 | 2 | Different, decrement | 2 | 1 |
| 3 | 1 | 1 | Different, decrement | 2 | 0 |
| 4 | 1 | 0 | Select 1, increment | 1 | 1 |
| 5 | 2 | 1 | Different, decrement | 1 | 0 |
| 6 | 2 | 0 | Select 2, increment | 2 | 1 |

Final:

```text
candidate = 2
count = 1
```

Output:

```text
2
```

### Why Does It Work?

Think of each different element as cancelling one occurrence of the current candidate.

Since the majority element occurs more than all other elements combined, it cannot be completely cancelled.

It will remain as the final candidate.

### Complexity

- Time: O(n)
- Auxiliary Space: O(1)

---

## 7. Comparison of All Approaches

| Approach | Time | Space |
|---|---|---|
| Brute Force | O(n²) | O(1) |
| HashMap | O(n) average | O(n) |
| Boyer-Moore | O(n) | O(1) |

**Best approach:** Boyer-Moore Voting Algorithm.

Reason:
- Only one traversal.
- No extra data structure.
- Constant auxiliary space.

---

## 8. Important Java Concepts

### HashMap

Stores elements along with their frequencies.

### getOrDefault()

Returns an existing frequency or a default value.

### Increment Operator

```java
count++;
```

Increases count by one.

### Decrement Operator

```java
count--;
```

Decreases count by one.

### Candidate Replacement

```java
if (count == 0) {
    candidate = nums[i];
}
```

When the voting balance becomes zero, select a new candidate.

---

## 9. Common Mistakes

1. Using `>= n / 2` instead of `> n / 2`.
2. Returning the frequency instead of the element.
3. Forgetting to reset the frequency for each brute-force candidate.
4. Updating the candidate at the wrong time.
5. Confusing the Boyer-Moore count with the actual frequency.
6. Assuming the final `count` represents the total frequency.
7. Using Boyer-Moore without verification when the problem does not guarantee a majority element.

### Important Interview Note

If a majority element is not guaranteed, Boyer-Moore only identifies a candidate. Perform a second traversal to verify whether its frequency is greater than n / 2.

---

## 10. Edge Cases

| Input | Expected Output |
|---|---:|
| [1] | 1 |
| [2,2] | 2 |
| [3,3,4] | 3 |
| [1,2,1,1,3,1,1] | 1 |
| [6,6,6,6,2,3,6] | 6 |

---

## 11. Interview Explanation

"I first considered the brute-force approach, where I count the frequency of each element using nested loops. This takes O(n²) time.

I improved it using a HashMap, which stores each element and its frequency. This reduces the average time complexity to O(n), but requires O(n) extra space.

For the optimal solution, I used the Boyer-Moore Voting Algorithm. Since the majority element appears more than all other elements combined, different elements can be cancelled against it without eliminating the majority element.

I maintain a candidate and a count. When the count becomes zero, I select a new candidate. Matching elements increase the count, while different elements decrease it.

This gives O(n) time and O(1) auxiliary space."

---

## 12. Revision Checklist

- [ ] Understand the majority condition.
- [ ] Implement brute force independently.
- [ ] Implement HashMap frequency counting.
- [ ] Understand `getOrDefault()`.
- [ ] Explain why `>` is required instead of `>=`.
- [ ] Understand candidate and count in Boyer-Moore.
- [ ] Dry-run the example without looking at notes.
- [ ] Explain the cancellation concept.
- [ ] Recall time and space complexities.
- [ ] Explain why verification is needed if majority is not guaranteed.

---

## 13. Git Commands

Run these commands from your local repository:

```bash
cd "C:\Users\Thrisha G V\OneDrive\Documents\leetcode-solutions"

git status

git add Arrays/Hashing/MajorityElement/MajorityElement.java

git add Arrays/Hashing/MajorityElement/MajorityElement.md

git commit -m "Add LeetCode 169 Majority Element"

git push origin main
```

---

## 14. Quick Revision

| Remember | Answer |
|---|---|
| Problem | Majority Element |
| LC Number | 169 |
| Majority condition | Frequency > n/2 |
| Better approach | HashMap |
| Optimal approach | Boyer-Moore Voting |
| Optimal time | O(n) |
| Optimal space | O(1) |
| Key variables | candidate, count |
| Main concept | Cancellation |
