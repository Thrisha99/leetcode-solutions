
# LeetCode 647 - Palindromic Substrings

## 1. Problem Information

| Field | Details |
|---|---|
| LeetCode Number | 647 |
| Problem Name | Palindromic Substrings |
| Topic | Strings |
| Pattern | Expand Around Center |
| Difficulty | Medium |
| Programming Language | Java |
| Time Complexity | O(n²) |
| Auxiliary Space | O(1) |

---

## 2. Problem Statement

Given a string `s`, return the number of palindromic substrings in it.

A palindrome is a string that reads the same forward and backward.

A substring is a contiguous sequence of characters within a string.

### Example 1

Input:
```text
s = "abc"
```

Output:
```text
3
```

Explanation:

The palindromic substrings are:

- "a"
- "b"
- "c"

Total = 3

### Example 2

Input:
```text
s = "aaa"
```

Output:
```text
6
```

Explanation:

The palindromic substrings are:

- "a" at index 0
- "a" at index 1
- "a" at index 2
- "aa" at indices 0–1
- "aa" at indices 1–2
- "aaa" at indices 0–2

Total = 6

### Important Observation

We count every occurrence separately.

For example, in `"aaa"`, the substring `"a"` occurs at three different positions. All three occurrences must be counted.

---

## 3. Pattern Identification

### Pattern: Expand Around Center

This problem uses the same pattern as:

**LeetCode 5 – Longest Palindromic Substring**

The difference is:

| LeetCode 5 | LeetCode 647 |
|---|---|
| Find the longest palindrome | Count all palindromes |
| Store the longest string | Maintain an integer count |
| Update the answer when a longer palindrome is found | Increment count whenever a palindrome is found |
| Return a String | Return an int |

### Why Expand Around Center?

Every palindrome has a center.

There are two possible center types.

**1. Odd-length palindrome**

It has one middle character.

Example:
```text
"aba"
```

Center:
```text
    a
   / \
  a   b
```

Initial pointers:
```java
l = i;
h = i;
```

**2. Even-length palindrome**

It has two middle characters.

Example:
```text
"abba"
```

Center:
```text
    b b
   /   \
  a     a
```

Initial pointers:
```java
l = i;
h = i + 1;
```

Both center types must be checked because palindromes can have odd or even lengths.

---

## 4. Your Java Code

```java
class Solution {
    public int countSubstrings(String s) {
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            count += expand(s, i, i);
            count += expand(s, i, i + 1);
        }

        return count;
    }

    public int expand(String s, int l, int h) {
        int count = 0;

        while (l >= 0 && h < s.length()
                && (s.charAt(l) == s.charAt(h))) {

            count++;
            l--;
            h++;
        }

        return count;
    }
}
```

Your implementation is correct.

---

## 5. Code Explanation

### Method 1: countSubstrings()

```java
int count = 0;
```

Creates a variable to store the total number of palindromic substrings.

Initially:
```text
count = 0
```

### Outer loop

```java
for (int i = 0; i < s.length(); i++)
```

Visits every possible center position in the string.

For a string of length 3:

```text
Index:  0   1   2
String: a   b   a
```

The loop visits:
```text
i = 0
i = 1
i = 2
```

### Odd-length expansion

```java
count += expand(s, i, i);
```

Both pointers start at the same index.

Example:
```text
String: "aba"

l = 1
h = 1
```

Both point to `'b'`.

Since the characters match, we find:
```text
"b"
```

Then expand outward:
```text
l = 0
h = 2
```

Compare:
```text
s.charAt(0) = 'a'
s.charAt(2) = 'a'
```

They match, so we find:
```text
"aba"
```

Then expand again:
```text
l = -1
h = 3
```

The boundary condition fails, so expansion stops.

Total palindromes from this center = 2.

### Even-length expansion

```java
count += expand(s, i, i + 1);
```

The pointers start next to each other.

Example:
```text
String: "abba"

l = 1
h = 2
```

Both point to `'b'`.

They match, so we find:
```text
"bb"
```

Expand outward:
```text
l = 0
h = 3
```

Compare:
```text
'a' == 'a'
```

They match, so we find:
```text
"abba"
```

Expand again:
```text
l = -1
h = 4
```

The boundary condition fails.

Total palindromes from this center = 2.

### Method 2: expand()

```java
public int expand(String s, int l, int h)
```

This helper method checks palindromes around a given center.

It receives:

- `s`: Input string.
- `l`: Left pointer.
- `h`: Right pointer.

```java
int count = 0;
```

Stores the number of palindromes found around this particular center.

### While condition

```java
while (l >= 0 && h < s.length()
        && (s.charAt(l) == s.charAt(h)))
```

Three conditions must be satisfied:

1. `l >= 0` — left pointer must remain inside the string.
2. `h < s.length()` — right pointer must remain inside the string.
3. `s.charAt(l) == s.charAt(h)` — both characters must match.

Java evaluates `&&` from left to right and stops when a condition is false. Therefore, the bounds are checked before accessing the characters.

### Count the palindrome

```java
count++;
```

Whenever the characters match, one new palindrome is found.

### Expand outward

```java
l--;
h++;
```

Move the left pointer one position backward and the right pointer one position forward.

### Return

```java
return count;
```

Returns the number of palindromes found around that center.

The outer method adds this returned value to the overall count.

---

## 6. Detailed Dry Run 1: Input = "aaa"

Input:
```text
s = "aaa"
```

Length:
```text
n = 3
```

Index representation:
```text
Index:  0   1   2
String: a   a   a
```

Expected output:
```text
6
```

### Initial State

```text
count = 0
```

### Iteration 1: i = 0

**A. Odd center**

Function call:
```java
expand(s, 0, 0)
```

Initial values:
```text
l = 0
h = 0
count = 0
```

| Step | l | h | Characters | Condition | Action |
|---|---:|---:|---|---|---|
| 1 | 0 | 0 | a == a | True | count = 1 |
| 2 | -1 | 1 | Boundary fails | False | Stop |

Palindrome found:
```text
"a"
```

Returned count = 1.

Outer count:
```text
count = 0 + 1 = 1
```

**B. Even center**

Function call:
```java
expand(s, 0, 1)
```

Initial values:
```text
l = 0
h = 1
count = 0
```

| Step | l | h | Characters | Condition | Action |
|---|---:|---:|---|---|---|
| 1 | 0 | 1 | a == a | True | count = 1 |
| 2 | -1 | 2 | Boundary fails | False | Stop |

Palindrome found:
```text
"aa"
```

Returned count = 1.

Outer count:
```text
count = 1 + 1 = 2
```

### Iteration 2: i = 1

**A. Odd center**

Function call:
```java
expand(s, 1, 1)
```

Initial values:
```text
l = 1
h = 1
count = 0
```

| Step | l | h | Characters | Condition | Action |
|---|---:|---:|---|---|---|
| 1 | 1 | 1 | a == a | True | count = 1 |
| 2 | 0 | 2 | a == a | True | count = 2 |
| 3 | -1 | 3 | Boundary fails | False | Stop |

Palindromes found:
```text
"a"
"aaa"
```

Returned count = 2.

Outer count:
```text
count = 2 + 2 = 4
```

**B. Even center**

Function call:
```java
expand(s, 1, 2)
```

Initial values:
```text
l = 1
h = 2
count = 0
```

| Step | l | h | Characters | Condition | Action |
|---|---:|---:|---|---|---|
| 1 | 1 | 2 | a == a | True | count = 1 |
| 2 | 0 | 3 | Right boundary fails | False | Stop |

Palindrome found:
```text
"aa"
```

Returned count = 1.

Outer count:
```text
count = 4 + 1 = 5
```

### Iteration 3: i = 2

**A. Odd center**

Function call:
```java
expand(s, 2, 2)
```

Initial values:
```text
l = 2
h = 2
count = 0
```

| Step | l | h | Characters | Condition | Action |
|---|---:|---:|---|---|---|
| 1 | 2 | 2 | a == a | True | count = 1 |
| 2 | 1 | 3 | Right boundary fails | False | Stop |

Palindrome found:
```text
"a"
```

Returned count = 1.

Outer count:
```text
count = 5 + 1 = 6
```

**B. Even center**

Function call:
```java
expand(s, 2, 3)
```

Initial values:
```text
l = 2
h = 3
```

Right pointer is outside the string.

Condition:
```java
h < s.length()
3 < 3
```

False.

No palindrome is found.

Returned count = 0.

Final count:
```text
count = 6 + 0 = 6
```

### Final Result

```text
Output = 6
```

All six occurrences:

| No. | Palindrome | Indices |
|---:|---|---|
| 1 | "a" | 0 |
| 2 | "a" | 1 |
| 3 | "a" | 2 |
| 4 | "aa" | 0–1 |
| 5 | "aa" | 1–2 |
| 6 | "aaa" | 0–2 |

---

## 7. Detailed Dry Run 2: Input = "abba"

Input:
```text
s = "abba"
```

Index representation:
```text
Index:  0   1   2   3
String: a   b   b   a
```

Expected output:
```text
6
```

### Iteration Summary

| i | Odd center result | Even center result | Total count |
|---:|---|---|---:|
| 0 | "a" = 1 | No match = 0 | 1 |
| 1 | "b" = 1 | "bb", "abba" = 2 | 4 |
| 2 | "b" = 1 | No match = 0 | 5 |
| 3 | "a" = 1 | No match = 0 | 6 |

### Important expansion at i = 1

Even center:
```java
expand(s, 1, 2)
```

Initial:
```text
l = 1
h = 2
```

First comparison:
```text
s.charAt(1) == s.charAt(2)
'b' == 'b'
```

Palindrome:
```text
"bb"
```

Increase count:
```text
count = 1
```

Expand:
```text
l = 0
h = 3
```

Second comparison:
```text
s.charAt(0) == s.charAt(3)
'a' == 'a'
```

Palindrome:
```text
"abba"
```

Increase count:
```text
count = 2
```

Expand again:
```text
l = -1
h = 4
```

Boundary condition fails.

This center contributes 2 palindromes.

### Final Result

```text
Output = 6
```

Palindromes:
```text
"a"      (index 0)
"b"      (index 1)
"b"      (index 2)
"a"      (index 3)
"bb"     (indices 1-2)
"abba"   (indices 0-3)
```

---

## 8. Dry Run 3: Input = "abc"

Input:
```text
s = "abc"
```

No adjacent characters match, so no palindrome can expand beyond a single character.

| i | Odd center | Even center | Running count |
|---:|---:|---:|---:|
| 0 | 1 ("a") | 0 | 1 |
| 1 | 1 ("b") | 0 | 2 |
| 2 | 1 ("c") | 0 | 3 |

Output:
```text
3
```

---

## 9. Complexity Analysis

### Time Complexity: O(n²)

There are `n` possible center positions.

For each position:
- One odd-length expansion.
- One even-length expansion.

In the worst case, each expansion can travel across the string.

Therefore:
```text
O(n * n) = O(n²)
```

### Auxiliary Space Complexity: O(1)

Only a constant number of variables are used:
- `count`
- `i`
- `l`
- `h`

No additional array, HashMap, or DP table is created.

---

## 10. Comparison of Approaches

| Approach | Time Complexity | Auxiliary Space |
|---|---|---|
| Brute Force | O(n³) | O(1), excluding substring allocations |
| Dynamic Programming | O(n²) | O(n²) |
| Expand Around Center | O(n²) | O(1) |

**Preferred approach:** Expand Around Center.

It achieves quadratic time with constant auxiliary space.

---

## 11. Common Mistakes

1. **Checking only odd-length palindromes**

   This misses even-length palindromes such as `"bb"` and `"abba"`.

2. **Checking only even-length palindromes**

   This misses odd-length palindromes such as `"aba"`.

3. **Returning the longest palindrome instead of the count**

   This is a different problem (LeetCode 5).

4. **Counting only unique palindrome strings**

   The problem counts occurrences, not distinct values.

5. **Forgetting to expand outward**

   After finding a matching pair, update:
   ```java
   l--;
   h++;
   ```

6. **Incorrect boundary conditions**

   Always check:
   ```java
   l >= 0 && h < s.length()
   ```
   before accessing characters.

7. **Using `count++` only once per center**

   One center can produce multiple palindromes, such as `"a"`, `"aa"`, and `"aaa"`.

---

## 12. Important Java Concepts

### `charAt()`

Returns the character at a particular index.

```java
s.charAt(0)
```

For `"abc"`:
```text
'a'
```

### `length()`

Returns the number of characters.

```java
s.length()
```

For `"abc"`:
```text
3
```

### `&&` Logical AND

All conditions must be true.

```java
l >= 0 && h < s.length()
```

Java uses short-circuit evaluation, so it stops evaluating once a condition is false.

### Helper Method

```java
expand(s, i, i)
```

A separate method is used to avoid repeating the palindrome-expansion logic.

It returns the number of palindromes found around the selected center.

### `count +=`

Adds the returned value to the existing count.

```java
count += expand(s, i, i);
```

Equivalent to:
```java
count = count + expand(s, i, i);
```

---

## 13. LeetCode 5 vs LeetCode 647

Both problems use the same palindrome expansion technique.

### LeetCode 5: Longest Palindromic Substring

```java
String lps = "";

if (pal.length() > lps.length()) {
    lps = pal;
}
```

The objective is to store the longest palindrome.

### LeetCode 647: Palindromic Substrings

```java
count++;
```

The objective is to count every palindrome found.

**Remember:**

- LC 5 → Compare lengths and update the answer.
- LC 647 → Increment count for every valid expansion.

---

## 14. Interview Explanation

"I solved this problem using the Expand Around Center technique.

Every palindrome has either one center character for odd-length palindromes or two center characters for even-length palindromes.

I iterate through every index in the string and check both types of centers.

Whenever the left and right characters match, I increment the count and expand outward by moving the left pointer backward and the right pointer forward.

I use a helper method to count the palindromes found around each center. The returned count is added to the overall result.

The time complexity is O(n²), and the auxiliary space complexity is O(1)."

---

## 15. Pattern Recognition Checklist

When should I use Expand Around Center?

- [ ] The problem involves palindromic substrings.
- [ ] I need to find the longest palindrome.
- [ ] I need to count palindrome occurrences.
- [ ] I can identify a possible center.
- [ ] I need to expand outward while characters match.

### Remember the two center patterns

Odd:
```java
expand(s, i, i);
```

Even:
```java
expand(s, i, i + 1);
```

---

## 16. Edge Cases

| Input | Expected Output | Reason |
|---|---:|---|
| `"a"` | 1 | Single character |
| `"abc"` | 3 | Only individual characters |
| `"aaa"` | 6 | Every possible substring is a palindrome |
| `"abba"` | 6 | Includes even-length palindrome |
| `"racecar"` | 10 | Contains odd-length palindromes |
| `"abccba"` | 9 | Contains even-length palindromes |

---

## 17. Revision Checklist

- [ ] Understand what a palindrome is.
- [ ] Understand substring vs subsequence.
- [ ] Understand odd-length centers.
- [ ] Understand even-length centers.
- [ ] Understand the `expand()` helper method.
- [ ] Understand why the pointers move outward.
- [ ] Understand why every match increments count.
- [ ] Dry-run `"aaa"` without looking at the notes.
- [ ] Dry-run `"abba"` without looking at the notes.
- [ ] Explain O(n²) time complexity.
- [ ] Explain O(1) auxiliary space.
- [ ] Compare LC 5 and LC 647.

---

## 18. Git Commands

Open the terminal inside your local repository:

```bash
cd "C:\Users\Thrisha G V\OneDrive\Documents\leetcode-solutions"
```

Check the changes:

```bash
git status
```

Add both files:

```bash
git add Strings/Palindrome/PalindromicSubstrings.java
git add Strings/Palindrome/PalindromicSubstrings.md
```

Commit:

```bash
git commit -m "Add LeetCode 647 Palindromic Substrings"
```

Push to GitHub:

```bash
git push origin main
```

GitHub repository:

https://github.com/Thrisha99/leetcode-solutions

---

## 19. Final Learning Summary

**Problem:** LeetCode 647 – Palindromic Substrings

**Pattern:** Expand Around Center

**Main logic:**
```text
For every index:
    Expand around odd center
    Expand around even center
    Count every matching expansion
Return total count
```

**Complexities:**
```text
Time: O(n²)
Auxiliary Space: O(1)
```

**Connection to previous problem:**

LeetCode 5 and LeetCode 647 use the same expansion technique. The main difference is what we do when a palindrome is found.
