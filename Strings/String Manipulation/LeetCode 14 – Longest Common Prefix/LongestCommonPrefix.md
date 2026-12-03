
# LeetCode 14 – Longest Common Prefix

**Difficulty:** Easy  
**Topic:** Strings  
**Pattern:** Vertical Scanning / Character Comparison  
**Language:** Java

---

# 1. Problem Statement

Given an array of strings `strs`, find the longest common prefix string among all strings.

If there is no common prefix, return an empty string `""`.

### What is a Prefix?

A prefix is a sequence of characters that appears at the beginning of a string.

Example:

```text
String = "flower"

Possible prefixes:
"f"
"fl"
"flo"
"flow"
"flowe"
"flower"
```

A common prefix must appear at the beginning of EVERY string.

---

# 2. Examples

### Example 1

**Input:**
```text
strs = ["flower", "flow", "flight"]
```

**Output:**
```text
"fl"
```

**Explanation:**

- flower → fl
- flow → fl
- flight → fl

The longest common prefix is `"fl"`.

### Example 2

**Input:**
```text
strs = ["dog", "racecar", "car"]
```

**Output:**
```text
""
```

**Explanation:**

The first characters are different.

There is no common prefix.

### Example 3

**Input:**
```text
strs = ["interview", "internet", "internal"]
```

**Output:**
```text
"inter"
```

All strings start with `"inter"`.

---

# 3. Core Concept – Vertical Scanning

The main idea is to compare characters at the SAME INDEX across all strings.

Consider:

```text
strs = ["flower", "flow", "flight"]
```

Visual representation:

```text
Index:      0  1  2  3  4  5

String 1:   f  l  o  w  e  r
String 2:   f  l  o  w
String 3:   f  l  i  g  h  t
```

Compare column by column:

| Index | String 1 | String 2 | String 3 | Result |
|---|---|---|---|---|
| 0 | f | f | f | Match |
| 1 | l | l | l | Match |
| 2 | o | o | i | Mismatch |

At index 2, the characters are different.

Therefore, we stop.

Answer:

```text
"fl"
```

**Important:** Once a mismatch occurs, we cannot continue searching for a longer common prefix.

---

# 4. Understand the Code – Line by Line

## Step 1: Handle null and empty array

```java
if(strs == null || strs.length == 0){
    return "";
}
```

Two conditions:

- `strs == null`: The array does not exist.
- `strs.length == 0`: The array exists but contains no strings.

In either case, return an empty string.

### Important Java Difference

| Data type | Length |
|---|---|
| String | `str.length()` |
| Array | `arr.length` |

---

## Step 2: Outer loop

```java
for(int i = 0; i < strs[0].length(); i++){
```

We use the first string as our reference string.

`i` represents the character index being checked.

Example:

```text
strs[0] = "flower"

i = 0 → f
i = 1 → l
i = 2 → o
i = 3 → w
i = 4 → e
i = 5 → r
```

The loop checks each position of the first string.

---

## Step 3: Store the reference character

```java
char ch = strs[0].charAt(i);
```

`charAt(i)` returns the character at index `i`.

Example:

```text
strs[0] = "flower"

i = 0

ch = 'f'
```

We compare this character against the same index in all other strings.

---

## Step 4: Inner loop

```java
for(int j = 1; j < strs.length; j++){
```

This loop traverses the remaining strings.

Why start at 1?

Because `strs[0]` is already our reference string.

Example:

```text
strs = ["flower", "flow", "flight"]

j = 1 → "flow"
j = 2 → "flight"
```

---

## Step 5: The most important condition

```java
if(i >= strs[j].length() || strs[j].charAt(i) != ch){
    return strs[0].substring(0, i);
}
```

This condition checks TWO things.

### Condition A: Current string has ended

```java
i >= strs[j].length()
```

Example:

```text
strs = ["flower", "flow"]
```

When:

```text
i = 4
strs[j].length() = 4
```

There is no character at index 4 in `"flow"`.

We cannot continue.

Return the prefix found so far:

```text
"flow"
```

### Condition B: Characters do not match

```java
strs[j].charAt(i) != ch
```

Example:

```text
flower
flow
flight
    ↑
```

At index 2:

```text
strs[0].charAt(2) = 'o'
strs[2].charAt(2) = 'i'
```

Since:

```text
'o' != 'i'
```

Return the prefix:

```java
strs[0].substring(0, 2);
```

Output:

```text
"fl"
```

### Why use OR (||)?

We need to stop if EITHER:

1. The current string has ended.
2. The current character does not match.

If either condition is true, the common prefix cannot continue.

Java's `||` uses short-circuit evaluation. Therefore, if the string has ended, Java does not evaluate `charAt(i)`, preventing an index-out-of-bounds error.

---

## Step 6: Return the first string

```java
return strs[0];
```

Why do we need this?

Suppose:

```text
strs = ["apple", "apple", "apple"]
```

Every character matches.

The outer loop completes without finding a mismatch.

Therefore, the entire first string is the longest common prefix.

Output:

```text
"apple"
```

---

# 5. Complete Dry Run

Input:

```text
strs = ["flower", "flow", "flight"]
```

Initial setup:

```text
strs[0] = "flower"

i = 0
j = 1
```

### Iteration 1 – i = 0

Reference character:

```text
ch = 'f'
```

Compare:

```text
flower
flow
flight
^
```

| String | Character at index 0 |
|---|---|
| flower | f |
| flow | f |
| flight | f |

All match.

Continue.

### Iteration 2 – i = 1

Reference character:

```text
ch = 'l'
```

Compare:

```text
flower
flow
flight
 ^
```

| String | Character at index 1 |
|---|---|
| flower | l |
| flow | l |
| flight | l |

All match.

Continue.

### Iteration 3 – i = 2

Reference character:

```text
ch = 'o'
```

Compare:

```text
flower
flow
flight
  ^
```

| String | Character at index 2 |
|---|---|
| flower | o |
| flow | o |
| flight | i |

Mismatch found.

Condition:

```java
strs[j].charAt(i) != ch
```

becomes true.

Return:

```java
strs[0].substring(0, 2);
```

Result:

```text
"fl"
```

### Final Output

```text
"fl"
```

---

# 6. Understand substring(0, i)

This method is important in the solution.

```java
strs[0].substring(0, i);
```

It returns characters from index 0 up to, but NOT including, index `i`.

Example:

```text
String = "flower"

substring(0, 2) = "fl"
substring(0, 3) = "flo"
substring(0, 4) = "flow"
```

Remember:

The ending index is excluded.

---

# 7. Different Approaches

## Approach 1 – Brute Force

### Idea

1. Start with a possible prefix.
2. Check whether every string starts with that prefix.
3. If not, shorten the prefix.
4. Repeat until a common prefix is found.

A straightforward implementation can repeatedly check prefixes of decreasing length.

### Complexity

Time: O(n * m²) in a straightforward implementation.

Space: O(m) for prefix construction.

Limitation: Repeated prefix checks can perform unnecessary work.

---

## Approach 2 – Horizontal Scanning

### Idea

Take the first string as the initial prefix.

Compare it with each remaining string and shorten the prefix until it matches.

Example:

```text
strs = ["flower", "flow", "flight"]

Initial prefix = "flower"

Compare with "flow":
prefix = "flow"

Compare with "flight":
prefix = "fl"

Answer = "fl"
```

### Complexity

Time: O(n * m)

Auxiliary Space: O(1)

---

## Approach 3 – Vertical Scanning (CURRENT SOLUTION)

### Idea

1. Use the first string as reference.
2. Compare characters at the same index.
3. Check every other string.
4. Stop at the first mismatch or when any string ends.

### Complexity

Time: O(n * m)

Auxiliary Space: O(1)

### Why this approach is good

- Simple character comparison.
- Stops immediately at the first mismatch.
- No extra data structures.
- Easy to dry-run and explain in interviews.

---

## Approach 4 – Sorting

### Idea

1. Sort the string array alphabetically.
2. Compare the first and last strings.
3. Their common prefix is shared by all strings.

Example:

```text
Original:
["flower", "flow", "flight"]

Sorted:
["flight", "flow", "flower"]

Compare:
flight
flower

Common prefix = "fl"
```

### Complexity

Time: O(n log n * m) as a general upper bound.

Auxiliary Space: Depends on the sorting implementation.

---

# 8. Complexity Analysis

Let:

```text
n = Number of strings
m = Length of the shortest string
```

| Operation | Complexity |
|---|---|
| Null/empty check | O(1) |
| Outer loop | O(m) |
| Inner loop | O(n) |
| Character comparison | O(1) |
| substring creation | O(m) in Java |

### Final Complexity

**Time Complexity: O(n × m)**

In the worst case, every character of every string is checked.

**Auxiliary Space Complexity: O(1)**

Only a few variables are used:

- `i`
- `j`
- `ch`

Note: The returned prefix is an output String and can require O(m) space. The auxiliary working space remains O(1).

---

# 9. Edge Cases

| Input | Expected Output | Reason |
|---|---|---|
| `["flower","flow","flight"]` | `"fl"` | Common prefix |
| `["dog","racecar","car"]` | `""` | No common prefix |
| `["apple","apple"]` | `"apple"` | Identical strings |
| `["a","ab","abc"]` | `"a"` | Shortest string is a prefix |
| `["abc",""]` | `""` | Empty string |
| `["ab","ac"]` | `"a"` | First character matches |
| `["single"]` | `"single"` | Only one string |
| `["","abc"]` | `""` | First string is empty |

---

# 10. Common Mistakes

| Mistake | Correction |
|---|---|
| Using `strs.length()` | Use `strs.length` |
| Using `strs[0].length` | Use `strs[0].length()` |
| Starting inner loop at 0 | Start at 1 because first string is the reference |
| Comparing different indices | Always compare the same index |
| Forgetting string-length check | Prevents index-out-of-bounds errors |
| Using `substring(0, i+1)` | Use `substring(0, i)` because mismatch occurs at i |
| Forgetting final return | Return `strs[0]` if all characters match |

---

# 11. Java Methods Used

| Method / Property | Purpose |
|---|---|
| `strs.length` | Number of strings in an array |
| `str.length()` | Number of characters in a string |
| `charAt(i)` | Gets character at index i |
| `substring(0, i)` | Extracts prefix ending before index i |
| `equals()` | Compares String contents |

---

# 12. Interview Explanation

"I use the vertical scanning approach.

First, I handle the null and empty-array cases.

Then I take the first string as the reference and traverse its characters using an outer loop.

For each character index, I compare that character with the same index in every other string.

If any string ends or a character does not match, I immediately return the prefix from index zero up to the current index.

If all characters of the first string match across every other string, I return the first string itself.

The worst-case time complexity is O(n × m), where n is the number of strings and m is the length of the shortest string. The auxiliary space complexity is O(1)."

---

# 13. Pattern Recognition

Look for these clues in future problems:

- Find a common prefix among multiple strings.
- Compare characters at identical positions.
- Stop when the first mismatch occurs.
- Find the longest matching beginning of multiple strings.

Think:

**Vertical Scanning + Character Comparison**

### Connection with Previous String Problems

| LeetCode | Problem | Pattern |
|---|---|---|
| 125 | Valid Palindrome | Two Pointers |
| 242 | Valid Anagram | Frequency Counting |
| 438 | Find All Anagrams | Sliding Window |
| 14 | Longest Common Prefix | Vertical Scanning |
 
---

# 14. Revision Checklist

- [ ] Understand prefix vs substring.
- [ ] Understand vertical scanning.
- [ ] Understand why the first string is the reference.
- [ ] Understand the outer loop and inner loop.
- [ ] Understand `charAt(i)`.
- [ ] Understand `i >= strs[j].length()`.
- [ ] Understand the `||` condition.
- [ ] Understand `substring(0, i)`.
- [ ] Dry-run the code without looking at notes.
- [ ] Solve LC 14 independently again.

---

# 15. Git Commands

```bash
git add .
git commit -m "Add LeetCode 14 Longest Common Prefix"
git push origin main
```

---

**Key takeaway:**

When multiple strings are given and you need their longest common prefix, take one string as a reference and compare characters at the same index across all strings. Stop at the first mismatch.
