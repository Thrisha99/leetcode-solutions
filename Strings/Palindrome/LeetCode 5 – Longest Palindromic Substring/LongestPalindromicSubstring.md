
# Longest Palindromic Substring — LeetCode 5

## 1. BASIC INFORMATION

| Property | Details |
|---|---|
| Problem Number | LeetCode 5 |
| Problem Name | Longest Palindromic Substring |
| Difficulty | Medium |
| Topic | Strings |
| Main Pattern | Expand Around Center |
| Other Concepts | Two Pointers, String Traversal |
| Recommended Approach | Expand Around Center |
| Time Complexity | O(n²) |
| Auxiliary Space | O(1) |

### Problem Statement

Given a string `s`, return the longest palindromic substring in `s`.

A palindrome is a string that reads the same forward and backward.

### Examples

**Example 1**

Input:
```text
s = "babad"
```

Output:
```text
"bab"
```

Explanation:
`"aba"` is also a valid answer.

**Example 2**

Input:
```text
s = "cbbd"
```

Output:
```text
"bb"
```

**Example 3**

Input:
```text
s = "a"
```

Output:
```text
"a"
```

**Example 4**

Input:
```text
s = "ac"
```

Output:
```text
"a"
```

or

```text
"c"
```

### Important: Substring vs Subsequence

| Substring | Subsequence |
|---|---|
| Characters must be continuous | Characters need not be continuous |
| Example: "bab" | Example: "bdb" from "babad" |
| This problem requires substring | Not required here |

---

# 2. DATA STRUCTURES AND PATTERNS

## Data Structures Used

| Data Structure | Used? | Purpose |
|---|---|---|
| String | Yes | Stores input |
| Two pointers | Yes | Compare characters |
| 2D boolean array | Optional | Used in DP approach |
| HashMap | No | No frequency counting |
| HashSet | No | No uniqueness checking |
| Stack | No | No stack operations |
| ArrayList | No | Not required |

## Main Pattern: Expand Around Center

The most important observation:

**Every palindrome has a center.**

There are two types of palindrome centers.

### A. Odd-Length Palindrome

Example:

```text
b a b
  ^
 Center
```

The center is one character.

Initialize:

```java
int l = i;
int h = i;
```

Both pointers start at the same index.

### B. Even-Length Palindrome

Example:

```text
a b b a
  ^ ^
Center gap
```

The center is between two characters.

Initialize:

```java
int l = i - 1;
int h = i;
```

Pointers start at adjacent positions.

### Visual Difference

```text
ODD:

        C
        |
    b   a   b
    L       H


EVEN:

        C
        |
    a   b | b   a
        L   H
```

### Expansion Logic

```java
while (l >= 0 && h < s.length()
       && s.charAt(l) == s.charAt(h)) {

    l--;
    h++;
}
```

Meaning:

1. Check whether the left pointer is within the string.
2. Check whether the right pointer is within the string.
3. Compare both characters.
4. If they match, expand outward.
5. If they mismatch or cross the boundary, stop.

### Why substring(l + 1, h)?

After the expansion loop ends, both pointers are one position outside the valid palindrome.

Therefore:

```java
String pal = s.substring(l + 1, h);
```

Example:

```text
Palindrome = "bab"

After expansion:
l = -1
h = 3

substring(l + 1, h)
substring(0, 3)

Result = "bab"
```

Remember:

`substring(start, end)` includes the start index but excludes the end index.

---

# 3. SIMILARITY WITH PREVIOUSLY SOLVED PROBLEMS

| Previous Problem | Similarity | Difference |
|---|---|---|
| LC 344 - Reverse String | Two pointers | Here, pointers compare instead of swapping |
| LC 125 - Valid Palindrome | Compare left and right characters | Here, pointers start from the center |
| LC 680 - Valid Palindrome II | Palindrome checking | Here, find the longest substring |
| LC 14 - Longest Common Prefix | Character comparison | Here, expand around a center |
| LC 438 - Find All Anagrams | Pointer movement | No frequency array or fixed window here |

## Closest Similarity: LC 125

In LC 125:

```java
int left = 0;
int right = s.length() - 1;

while (left < right) {

    if (s.charAt(left) != s.charAt(right)) {
        return false;
    }

    left++;
    right--;
}
```

In LC 5:

```java
int l = i;
int h = i;

while (l >= 0 && h < s.length()
       && s.charAt(l) == s.charAt(h)) {

    l--;
    h++;
}
```

### Main Difference

LC 125:
- Start from the two ends.
- Move inward.
- Check whether the whole string is a palindrome.

LC 5:
- Start from a possible center.
- Move outward.
- Find the longest palindromic substring.

This is the main new pattern learned from LC 5.

---

# 4. DIFFERENT APPROACHES

## Approach 1: Brute Force

### Intuition

Generate every possible substring and check whether it is a palindrome.

If it is a palindrome, compare its length with the longest palindrome found so far.

### Example

```text
s = "babad"
```

Possible substrings:

```text
"b"
"ba"
"bab"
"baba"
"babad"

"a"
"ab"
"aba"
"abad"

"b"
"ba"
"bad"

"a"
"ad"

"d"
```

Check every substring.

| Substring | Palindrome? | Length |
|---|---|---:|
| "b" | Yes | 1 |
| "ba" | No | 2 |
| "bab" | Yes | 3 |
| "baba" | No | 4 |
| "babad" | No | 5 |
| "a" | Yes | 1 |
| "ab" | No | 2 |
| "aba" | Yes | 3 |

Longest palindrome = "bab" or "aba".

### Palindrome Checking

Use two pointers:

```java
boolean isPalindrome(String s, int l, int r) {

    while (l < r) {

        if (s.charAt(l) != s.charAt(r)) {
            return false;
        }

        l++;
        r--;
    }

    return true;
}
```

### Complexity

Number of substrings = O(n²).

Checking each substring = O(n).

Total time = O(n³).

Auxiliary space = O(1), excluding substring allocations.

### Disadvantage

Many characters are compared repeatedly.

---

## Approach 2: Dynamic Programming

### Intuition

Instead of checking the same inner substring repeatedly, store whether a substring is already a palindrome.

Create a 2D boolean array:

```java
boolean[][] dp = new boolean[n][n];
```

Meaning:

```java
dp[i][j] = true;
```

if the substring from index `i` to index `j` is a palindrome.

### Main Conditions

**Case 1: Single character**

Every single character is a palindrome.

```java
dp[i][i] = true;
```

**Case 2: Two characters**

If both characters match, it is a palindrome.

```java
s.charAt(i) == s.charAt(j)
```

**Case 3: More than two characters**

The first and last characters must match, and the inside substring must also be a palindrome.

Formula:

```text
dp[i][j] =
    s[i] == s[j] AND
    (j - i <= 2 OR dp[i + 1][j - 1])
```

### Example

```text
s = "babad"

Index:  0  1  2  3  4
        b  a  b  a  d
```

Selected substrings:

| Substring | First and last | Inner substring | Result |
|---|---|---|---|
| "b" | Same | Empty | True |
| "a" | Same | Empty | True |
| "bab" | b == b | "a" | True |
| "aba" | a == a | "b" | True |
| "baba" | b != a | Not needed | False |
| "abad" | a != d | Not needed | False |

The algorithm fills the DP table and tracks the longest palindrome.

### Complexity

Time Complexity: O(n²)

Auxiliary Space: O(n²)

### Disadvantage

Requires a 2D array.

---

## Approach 3: Expand Around Center

### Intuition

Every palindrome has a center.

Instead of generating every substring, check every possible center and expand outward.

Two center types:

```java
// Odd-length
l = i;
h = i;

// Even-length
l = i - 1;
h = i;
```

### Main Algorithm

1. Handle empty and single-character strings.
2. Initialize `lps = ""`.
3. Traverse each possible center.
4. Check odd-length palindrome.
5. Expand while characters match.
6. Extract palindrome using `substring(l + 1, h)`.
7. Update `lps` if the palindrome is longer.
8. Check even-length palindrome.
9. Repeat expansion and update.
10. Return `lps`.

### Complexity

Time: O(n²)

Auxiliary Space: O(1)

### Why Recommended?

- No 2D array.
- No HashMap.
- No extra data structure.
- Uses only two pointers.
- Handles both odd and even palindromes.

---

# 5. COMPLETE DRY RUN — ODD-LENGTH INPUT

## Input

```java
s = "babad";
```

Initial values:

```java
if (s.length() <= 1)
    return s;

String lps = "";
```

String representation:

```text
Index:  0  1  2  3  4
        b  a  b  a  d
```

The loop:

```java
for (int i = 1; i < s.length(); i++)
```

It processes:

```text
i = 1
i = 2
i = 3
i = 4
```

## ITERATION 1: i = 1

### A. Odd-Length Check

Initialization:

```java
int l = i;
int h = i;
```

Values:

```text
l = 1
h = 1
lps = ""
```

Visual:

```text
Index:  0  1  2  3  4
        b  a  b  a  d
           L/H
```

### Step 1

Condition:

```java
s.charAt(l) == s.charAt(h)
```

Substitute:

```java
s.charAt(1) == s.charAt(1)
'a' == 'a'
```

Result: TRUE.

Move pointers:

```java
l--;
h++;
```

New values:

```text
l = 0
h = 2
```

### Step 2

Visual:

```text
Index:  0  1  2  3  4
        b  a  b  a  d
        L     H
```

Comparison:

```java
s.charAt(0) == s.charAt(2)
'b' == 'b'
```

Result: TRUE.

Move pointers:

```java
l--;
h++;
```

New values:

```text
l = -1
h = 3
```

### Step 3

Boundary condition:

```java
l >= 0
```

Substitute:

```text
-1 >= 0
FALSE
```

Loop stops.

### Extract Palindrome

```java
String pal = s.substring(l + 1, h);
```

Substitute:

```java
pal = s.substring(-1 + 1, 3);
pal = s.substring(0, 3);
```

Result:

```text
pal = "bab"
```

Update condition:

```java
if (pal.length() > lps.length())
```

```text
3 > 0
TRUE
```

Update:

```java
lps = "bab";
```

Current longest palindrome:

```text
"bab"
```

### B. Even-Length Check

Reset:

```java
l = i - 1;
h = i;
```

Values:

```text
l = 0
h = 1
```

Visual:

```text
Index:  0  1  2  3  4
        b  a  b  a  d
        L  H
```

Comparison:

```java
s.charAt(0) == s.charAt(1)
'b' == 'a'
```

Result: FALSE.

Loop does not execute.

Extract:

```java
pal = s.substring(1, 1);
```

Result:

```text
pal = ""
```

Update check:

```text
0 > 3
FALSE
```

No update.

End of iteration 1:

```text
lps = "bab"
```

---

## ITERATION 2: i = 2

### A. Odd-Length Check

Initialization:

```java
l = 2;
h = 2;
```

Visual:

```text
Index:  0  1  2  3  4
        b  a  b  a  d
              L/H
```

### Step 1

```java
s.charAt(2) == s.charAt(2)
'b' == 'b'
```

TRUE.

Move:

```text
l = 1
h = 3
```

### Step 2

```java
s.charAt(1) == s.charAt(3)
'a' == 'a'
```

TRUE.

Move:

```text
l = 0
h = 4
```

### Step 3

```java
s.charAt(0) == s.charAt(4)
'b' == 'd'
```

FALSE.

Expansion stops.

### Extract

```java
pal = s.substring(l + 1, h);
pal = s.substring(1, 4);
```

Result:

```text
pal = "aba"
```

Update condition:

```text
pal.length() = 3
lps.length() = 3

3 > 3
FALSE
```

No update.

```text
lps = "bab"
```

IMPORTANT:

Both `"bab"` and `"aba"` have length 3.

Your code uses `>` and therefore keeps the first palindrome found.

Both are valid answers.

### B. Even-Length Check

Reset:

```java
l = i - 1;
h = i;
```

Values:

```text
l = 1
h = 2
```

Comparison:

```java
s.charAt(1) == s.charAt(2)
'a' == 'b'
```

FALSE.

Extract:

```java
pal = s.substring(2, 2);
```

Result:

```text
pal = ""
```

No update.

End of iteration 2:

```text
lps = "bab"
```

---

## ITERATION 3: i = 3

### A. Odd-Length Check

Initialization:

```text
l = 3
h = 3
```

Comparison:

```java
s.charAt(3) == s.charAt(3)
'a' == 'a'
```

TRUE.

Move:

```text
l = 2
h = 4
```

Comparison:

```java
s.charAt(2) == s.charAt(4)
'b' == 'd'
```

FALSE.

Extract:

```java
pal = s.substring(3, 4);
```

Result:

```text
pal = "a"
```

Update check:

```text
1 > 3
FALSE
```

No update.

### B. Even-Length Check

Initialization:

```text
l = 2
h = 3
```

Comparison:

```java
s.charAt(2) == s.charAt(3)
'b' == 'a'
```

FALSE.

Extracted palindrome:

```text
""
```

No update.

End:

```text
lps = "bab"
```

---

## ITERATION 4: i = 4

### A. Odd-Length Check

Initialization:

```text
l = 4
h = 4
```

Comparison:

```java
s.charAt(4) == s.charAt(4)
'd' == 'd'
```

TRUE.

Move:

```text
l = 3
h = 5
```

Now `h = 5`, which is outside the string.

Loop stops.

Extract:

```java
pal = s.substring(4, 5);
```

Result:

```text
"d"
```

No update.

### B. Even-Length Check

Initialization:

```text
l = 3
h = 4
```

Comparison:

```java
s.charAt(3) == s.charAt(4)
'a' == 'd'
```

FALSE.

Extracted palindrome:

```text
""
```

No update.

### FINAL RESULT

```java
return lps;
```

Output:

```text
"bab"
```

The answer `"aba"` is also valid.

### Odd Input: Final Summary

| i | Odd palindrome | Even palindrome | lps after iteration |
|---:|---|---|---|
| 1 | "bab" | "" | "bab" |
| 2 | "aba" | "" | "bab" |
| 3 | "a" | "" | "bab" |
| 4 | "d" | "" | "bab" |

---

# 6. COMPLETE DRY RUN — EVEN-LENGTH INPUT

## Input

```java
s = "cbbd";
```

Initial:

```java
String lps = "";
```

String representation:

```text
Index:  0  1  2  3
        c  b  b  d
```

Loop values:

```text
i = 1
i = 2
i = 3
```

## ITERATION 1: i = 1

### A. Odd-Length Check

Initialization:

```java
l = 1;
h = 1;
```

Visual:

```text
Index:  0  1  2  3
        c  b  b  d
           L/H
```

Comparison:

```java
s.charAt(1) == s.charAt(1)
'b' == 'b'
```

TRUE.

Move pointers:

```text
l = 0
h = 2
```

Next comparison:

```java
s.charAt(0) == s.charAt(2)
'c' == 'b'
```

FALSE.

Extract:

```java
pal = s.substring(1, 2);
```

Result:

```text
pal = "b"
```

Update:

```text
1 > 0
TRUE

lps = "b"
```

### B. Even-Length Check

Reset:

```java
l = 0;
h = 1;
```

Visual:

```text
Index:  0  1  2  3
        c  b  b  d
        L  H
```

Comparison:

```java
s.charAt(0) == s.charAt(1)
'c' == 'b'
```

FALSE.

Extract:

```java
pal = s.substring(1, 1);
```

Result:

```text
""
```

No update.

End of iteration 1:

```text
lps = "b"
```

---

## ITERATION 2: i = 2

### A. Odd-Length Check

Initialization:

```java
l = 2;
h = 2;
```

Comparison:

```java
s.charAt(2) == s.charAt(2)
'b' == 'b'
```

TRUE.

Move:

```text
l = 1
h = 3
```

Next comparison:

```java
s.charAt(1) == s.charAt(3)
'b' == 'd'
```

FALSE.

Extract:

```java
pal = s.substring(2, 3);
```

Result:

```text
"b"
```

Update check:

```text
1 > 1
FALSE
```

No update.

### B. Even-Length Check

This is the important part.

Reset:

```java
l = i - 1;
h = i;
```

Values:

```text
l = 1
h = 2
```

Visual:

```text
Index:  0  1  2  3
        c  b  b  d
           L  H
```

### Step 1

Comparison:

```java
s.charAt(1) == s.charAt(2)
'b' == 'b'
```

TRUE.

Move pointers:

```java
l--;
h++;
```

New values:

```text
l = 0
h = 3
```

### Step 2

Visual:

```text
Index:  0  1  2  3
        c  b  b  d
        L        H
```

Comparison:

```java
s.charAt(0) == s.charAt(3)
'c' == 'd'
```

FALSE.

Expansion stops.

### Extract Palindrome

```java
pal = s.substring(l + 1, h);
```

Substitute:

```java
pal = s.substring(0 + 1, 3);
pal = s.substring(1, 3);
```

Result:

```text
"bb"
```

Update condition:

```text
pal.length() = 2
lps.length() = 1

2 > 1
TRUE
```

Update:

```java
lps = "bb";
```

End of iteration 2:

```text
lps = "bb"
```

---

## ITERATION 3: i = 3

### A. Odd-Length Check

Initialization:

```java
l = 3;
h = 3;
```

Comparison:

```java
s.charAt(3) == s.charAt(3)
'd' == 'd'
```

TRUE.

Move:

```text
l = 2
h = 4
```

Right pointer is outside the string.

Extract:

```java
pal = s.substring(3, 4);
```

Result:

```text
"d"
```

No update.

### B. Even-Length Check

Initialization:

```java
l = 2;
h = 3;
```

Comparison:

```java
s.charAt(2) == s.charAt(3)
'b' == 'd'
```

FALSE.

Extracted palindrome:

```text
""
```

No update.

### FINAL RESULT

```java
return lps;
```

Output:

```text
"bb"
```

### Even Input: Final Summary

| i | Odd palindrome | Even palindrome | lps after iteration |
|---:|---|---|---|
| 1 | "b" | "" | "b" |
| 2 | "b" | "bb" | "bb" |
| 3 | "d" | "" | "bb" |

---

# 7. COMPLETE DRY RUN COMPARISON

| Detail | Odd input | Even input |
|---|---|---|
| Input | "babad" | "cbbd" |
| Longest palindrome | "bab" | "bb" |
| Center type | Odd | Even |
| Center initialization | `(i, i)` | `(i-1, i)` |
| Longest length | 3 | 2 |
| Final result | "bab" | "bb" |

### Most Important Concept

For an odd palindrome:

```java
l = i;
h = i;
```

For an even palindrome:

```java
l = i - 1;
h = i;
```

Always check both.

---

# 8. VARIABLE EXPLANATION

| Variable | Initial value | Purpose |
|---|---|---|
| `s` | Input | Original string |
| `lps` | `""` | Longest palindrome found |
| `i` | 1 | Current center |
| `l` | `i` or `i-1` | Left pointer |
| `h` | `i` | Right pointer |
| `pal` | Extracted substring | Current palindrome |

### Why does lps start as an empty string?

It stores the best palindrome found so far.

For every valid input with at least one character, the algorithm will find at least a single-character palindrome.

### Why does the loop start at i = 1?

For this implementation, every even center is represented by `(i - 1, i)`, and the odd center at index 0 cannot produce a palindrome longer than one character.

Since the algorithm already finds single-character palindromes at later indices, this does not affect the returned longest length.

An alternative implementation can start from `i = 0`, provided the even-center pointers are checked safely.

---

# 9. IMPORTANT JAVA METHODS

| Method | Purpose | Example |
|---|---|---|
| `length()` | Returns string length | `s.length()` |
| `charAt()` | Gets character at index | `s.charAt(2)` |
| `substring()` | Extracts part of string | `s.substring(1, 3)` |

### substring() Important Rule

```java
s.substring(start, end);
```

- Start index is included.
- End index is excluded.

Example:

```java
String s = "babad";

System.out.println(s.substring(0, 3));
```

Output:

```text
bab
```

---

# 10. EDGE CASES

| Input | Expected Output | Reason |
|---|---|---|
| `""` | `""` | Empty string |
| `"a"` | `"a"` | Single character |
| `"ac"` | `"a"` or `"c"` | No longer palindrome |
| `"bb"` | `"bb"` | Even palindrome |
| `"aba"` | `"aba"` | Odd palindrome |
| `"abba"` | `"abba"` | Even palindrome |
| `"aaaa"` | `"aaaa"` | All characters match |
| `"racecar"` | `"racecar"` | Entire string is palindrome |
| `"abcde"` | Any single character | No longer palindrome |

---

# 11. COMMON MISTAKES

### Mistake 1: Checking only odd centers

If we check only:

```java
l = i;
h = i;
```

We miss:

```text
abba
bb
```

### Mistake 2: Checking only even centers

If we check only:

```java
l = i - 1;
h = i;
```

We miss:

```text
bab
aba
```

### Mistake 3: Wrong substring indices

Incorrect:

```java
s.substring(l, h);
```

Correct:

```java
s.substring(l + 1, h);
```

Because the pointers have already moved one position outside the palindrome.

### Mistake 4: Boundary check after charAt()

Unsafe ordering:

```java
while (s.charAt(l) == s.charAt(h)) {
    l--;
    h++;

    if (l == -1 || h == s.length()) {
        break;
    }
}
```

Safer:

```java
while (l >= 0 && h < s.length()
       && s.charAt(l) == s.charAt(h)) {

    l--;
    h++;
}
```

### Mistake 5: Updating when the new palindrome is shorter

Correct:

```java
if (pal.length() > lps.length()) {
    lps = pal;
}
```

### Mistake 6: Forgetting that multiple answers may exist

For `"babad"`:

```text
"bab"
"aba"
```

Both are correct.

Using `>` keeps the first longest palindrome found.

---

# 12. TIME AND SPACE COMPLEXITY

## Expand Around Center

There are approximately `2n - 1` possible centers.

For each center, pointers can expand up to O(n) positions.

Therefore:

Time Complexity:

```text
O(n) centers × O(n) expansion
= O(n²)
```

Auxiliary Space:

```text
O(1)
```

Only a fixed number of variables are used.

The returned substring can require O(n) output storage.

## Comparison

| Approach | Time | Auxiliary Space |
|---|---:|---:|
| Brute Force | O(n³) | O(1)* |
| Dynamic Programming | O(n²) | O(n²) |
| Expand Around Center | O(n²) | O(1) |
| Manacher's Algorithm | O(n) | O(n) |

*Excluding temporary substring allocations.

---

# 13. INTERVIEW EXPLANATION

"I solved the Longest Palindromic Substring problem using the Expand Around Center technique.

The main observation is that every palindrome has a center. For odd-length palindromes, the center is a single character. For even-length palindromes, the center is the gap between two adjacent characters.

I iterate through the string and check both types of centers. I expand two pointers outward while the characters match.

After expansion, I extract the valid palindrome using substring and update the longest palindrome found so far.

The time complexity is O(n²), and the auxiliary space complexity is O(1)."

---

# 14. PATTERN RECOGNITION FOR FUTURE PROBLEMS

When a problem asks you to:

- Find a palindrome.
- Find the longest palindromic substring.
- Check symmetric characters.
- Expand around a middle position.

Think about:

```text
EXPAND AROUND CENTER
```

Remember:

```text
Odd center  = (i, i)
Even center = (i-1, i)
```

Related LeetCode problems to revise:

| Problem | Topic |
|---|---|
| LC 125 - Valid Palindrome | Two Pointers |
| LC 680 - Valid Palindrome II | Palindrome |
| LC 647 - Palindromic Substrings | Expand Around Center |
| LC 516 - Longest Palindromic Subsequence | Dynamic Programming |

---

# 15. REVISION CHECKLIST

- [ ] Understand substring vs subsequence.
- [ ] Understand odd-length palindrome.
- [ ] Understand even-length palindrome.
- [ ] Understand Expand Around Center.
- [ ] Understand why both centers are necessary.
- [ ] Understand left and right pointer movement.
- [ ] Understand why substring(l + 1, h) is used.
- [ ] Dry run `"babad"`.
- [ ] Dry run `"cbbd"`.
- [ ] Remember O(n²) time complexity.
- [ ] Remember O(1) auxiliary space.
- [ ] Practice LC 647 - Palindromic Substrings.

---

# 16. GIT COMMANDS

Open terminal inside:

```text
C:\Users\Thrisha G V\OneDrive\Documents\leetcode-solutions
```

### Step 1: Check Git status

```bash
git status
```

### Step 2: Add Java file

```bash
git add Strings/Palindrome/LongestPalindromicSubstring.java
```

### Step 3: Add Markdown file

```bash
git add Strings/Palindrome/LongestPalindromicSubstring.md
```

### Step 4: Commit

```bash
git commit -m "Add LeetCode 5 Longest Palindromic Substring"
```

### Step 5: Push

```bash
git push origin main
```

Repository:

https://github.com/Thrisha99/leetcode-solutions

---

# 17. FINAL PROGRESS RECORD

| Item | Status |
|---|---|
| Problem | LC 5 - Longest Palindromic Substring |
| Difficulty | Medium |
| Topic | Strings |
| Pattern | Expand Around Center |
| Odd center | Understood |
| Even center | Understood |
| Brute Force | Studied |
| Dynamic Programming | Studied |
| Optimal standard approach | Expand Around Center |
| Time Complexity | O(n²) |
| Auxiliary Space | O(1) |
| Dry Run: babad | Completed |
| Dry Run: cbbd | Completed |
| Java implementation | Completed |
| Git notes | Prepared |

**Main takeaway:**

The most important learning from this problem is knowing that a palindrome can have either a single-character center or a two-character center. Always check both.
