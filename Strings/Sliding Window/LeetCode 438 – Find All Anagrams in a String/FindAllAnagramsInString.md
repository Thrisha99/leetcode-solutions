
# LeetCode 438 – Find All Anagrams in a String

**Difficulty:** Medium  
**Topics:** String, Sliding Window, Frequency Array  
**Pattern:** Fixed-Size Sliding Window  
**Language:** Java

---

# 1. Problem Statement

Given two strings `s` and `p`, return a list of all
the starting indices of `p`'s anagrams in `s`.

An anagram is a word formed by rearranging the
characters of another word.

### Example 1

**Input:**
```text
s = "cbaebabacd"
p = "abc"
```

**Output:**
```text
[0,6]
```

**Explanation:**

- Substring `"cba"` starting at index 0 is an anagram of `"abc"`.
- Substring `"bac"` starting at index 6 is an anagram of `"abc"`.

### Example 2

**Input:**
```text
s = "abab"
p = "ab"
```

**Output:**
```text
[0,1,2]
```

**Explanation:**

- `"ab"` at index 0
- `"ba"` at index 1
- `"ab"` at index 2

All three substrings are anagrams of `"ab"`.

**Important:** Overlapping anagrams must also be included.

---

# 2. Understand the Core Concept

The main concept used in this problem is:

## Fixed-Size Sliding Window + Frequency Array

We need to find substrings in `s` that:

1. Have exactly the same length as `p`.
2. Contain exactly the same characters.
3. Have the same character frequencies.

### Why Frequency Array?

Consider:

```text
p = "abc"
```

Its character frequencies are:

| Character | Frequency |
|---|---:|
| a | 1 |
| b | 1 |
| c | 1 |

Now consider:

```text
substring = "cba"
```

Its frequencies are:

| Character | Frequency |
|---|---:|
| a | 1 |
| b | 1 |
| c | 1 |

Both frequency arrays are equal.

Therefore, `"cba"` is an anagram of `"abc"`.

**Important concept:**

Anagrams do not need to have characters in the same order. They only need the same character frequencies.

---

# 3. Understand the Two Frequency Arrays

Our code uses:

```java
int[] freq = new int[26];
int[] fr = new int[26];
```

### Array 1: freq

Stores the frequency of every character in `p`.

It remains unchanged throughout the algorithm.

### Array 2: fr

Stores the frequency of characters in the current window of `s`.

It changes whenever the sliding window moves.

### Why size 26?

The problem specifies lowercase English letters.

There are 26 letters:

```text
a b c d e f g h i j k l m
n o p q r s t u v w x y z
```

We calculate the array index using:

```java
character - 'a'
```

Example:

| Character | Calculation | Array Index |
|---|---|---:|
| a | 'a' - 'a' | 0 |
| b | 'b' - 'a' | 1 |
| c | 'c' - 'a' | 2 |
| d | 'd' - 'a' | 3 |
| z | 'z' - 'a' | 25 |

---

# 4. Understand the Sliding Window

We use three important variables:

```java
int l = 0;
int r = 0;
int len = p.length();
```

| Variable | Purpose |
|---|---|
| l | Left boundary of the window |
| r | Right boundary of the window |
| len | Required window size |

### Window size formula

```java
r - l + 1
```

Example:

```text
s = "cba"
```

```text
Index:  0  1  2
        c  b  a
        |-----|
         Window
```

Here:

```text
l = 0
r = 2

Window size = 2 - 0 + 1 = 3
```

The window size must always equal `p.length()` before comparing frequencies.

---

# 5. Complete Algorithm – Step by Step

### Step 1: Create the result list

```java
List<Integer> list = new ArrayList<>();
```

Stores the starting indices of all matching anagrams.

### Step 2: Create frequency arrays

```java
int[] freq = new int[26];
int[] fr = new int[26];
```

- `freq` stores frequencies of `p`.
- `fr` stores frequencies of the current window.

### Step 3: Check the string lengths

```java
if(p.length() > s.length()) return list;
```

If `p` is longer than `s`, a matching substring is impossible.

### Step 4: Build the frequency array of p

```java
for(int i=0; i<p.length(); i++){
    freq[p.charAt(i)-'a']++;
}
```

This counts how many times each character occurs in `p`.

### Step 5: Initialize pointers

```java
int l = 0;
int r = 0;
int len = p.length();
```

- `l` starts at index 0.
- `r` starts at index 0.
- `len` stores the fixed window size.

### Step 6: Start the sliding window

```java
while(r < s.length()){
    fr[s.charAt(r)-'a']++;
```

Add the incoming character at index `r` to the current window frequency.

### Step 7: Check the window size

```java
if(r-l+1 == len)
```

Only compare frequencies when the window has exactly `len` characters.

### Step 8: Compare the frequency arrays

```java
if(Arrays.equals(freq,fr)){
    list.add(l);
}
```

`Arrays.equals()` compares both arrays element by element.

If both arrays are equal, the current substring is an anagram.

Add its starting index `l` to the result.

### Step 9: Remove the outgoing character

```java
fr[s.charAt(l)-'a']--;
```

The leftmost character is removed from the current window.

Its frequency is decreased by 1.

### Step 10: Move the left pointer

```java
l++;
```

Move the left boundary one position forward.

### Step 11: Move the right pointer

```java
r++;
```

Move the right boundary one position forward to include the next character.

### Step 12: Return the result

```java
return list;
```

Returns all the starting indices of anagrams.

---

# 6. Detailed Dry Run

Consider:

```text
s = "cbaebabacd"
p = "abc"
```

### Initial Setup

```text
p = "abc"

freq[a] = 1
freq[b] = 1
freq[c] = 1

len = 3

l = 0
r = 0
```

Target frequency:

| Character | a | b | c |
|---|---:|---:|---:|
| freq | 1 | 1 | 1 |

All other character frequencies are 0.

### Iteration 1

```text
r = 0
Character = c
```

Add `c` to the window.

```text
Window = "c"
```

Current window size:

```text
0 - 0 + 1 = 1
```

Required size = 3.

No comparison yet.

### Iteration 2

```text
r = 1
Character = b
```

Add `b`.

```text
Window = "cb"
```

Window size:

```text
1 - 0 + 1 = 2
```

Still smaller than 3.

No comparison yet.

### Iteration 3

```text
r = 2
Character = a
```

Add `a`.

```text
Window = "cba"
```

Window size:

```text
2 - 0 + 1 = 3
```

Now compare frequencies.

| Character | Target freq | Window freq |
|---|---:|---:|
| a | 1 | 1 |
| b | 1 | 1 |
| c | 1 | 1 |

Both arrays are equal.

Therefore:

```java
list.add(0);
```

Result:

```text
[0]
```

Now remove the outgoing character:

```java
fr[s.charAt(l)-'a']--;
l++;
```

Remove `c` and move `l` to 1.

---

### Remaining Iterations

The same process continues for every window.

| Start | End | Window | Anagram? | Result |
|---:|---:|---|---|---|
| 0 | 2 | cba | Yes | 0 |
| 1 | 3 | bae | No | - |
| 2 | 4 | aeb | No | - |
| 3 | 5 | eba | No | - |
| 4 | 6 | bab | No | - |
| 5 | 7 | aba | No | - |
| 6 | 8 | bac | Yes | 6 |
| 7 | 9 | acd | No | - |

### Final Output

```text
[0,6]
```

---

# 7. Visual Sliding Window Representation

Input:

```text
s = c b a e b a b a c d
p = a b c
```

Window size = 3.

```text
Index:  0 1 2 3 4 5 6 7 8 9

Step 1:
        [c b a] e b a b a c d
         YES
         Add index 0

Step 2:
         c [b a e] b a b a c d
           NO

Step 3:
         c b [a e b] a b a c d
             NO

Step 4:
         c b a [e b a] b a c d
               NO

Step 5:
         c b a e [b a b] a c d
                 NO

Step 6:
         c b a e b [a b a] c d
                   NO

Step 7:
         c b a e b a [b a c] d
                     YES
                     Add index 6

Step 8:
         c b a e b a b [a c d]
                       NO
```

Final answer:

```text
[0,6]
```

---

# 8. Different Approaches to This Problem

## Approach 1: Brute Force – Sorting

### Idea

1. Generate every substring of length `p.length()`.
2. Sort the substring.
3. Sort `p`.
4. Compare both sorted strings.
5. If equal, store the starting index.

Example:

```text
p = "abc"

substring = "cba"

Sorted p         = "abc"
Sorted substring = "abc"

Both are equal.
```

### Complexity

Let:
- n = length of s
- m = length of p

Time Complexity:

```text
O((n-m+1) * m log m)
```

Space Complexity:

```text
O(m)
```

**Limitation:** Sorting every window repeatedly is inefficient.

---

## Approach 2: Frequency Array + Sliding Window

### Idea

1. Build the frequency array of `p`.
2. Build the frequency array of the current window.
3. Compare both arrays.
4. Record the starting index if equal.
5. Remove the outgoing character.
6. Add the incoming character.

This is the approach implemented in your Java code.

### Complexity

Time:

```text
O(n)
```

Because comparing two arrays of 26 elements takes constant time.

Space:

```text
O(1) auxiliary space
```

**Advantage:** Efficient and easy to understand.

---

## Approach 3: Optimized Sliding Window Using Match Count

### Idea

Instead of comparing all 26 frequency positions for every window, maintain a variable that tracks how many character frequencies currently match the target.

When a character enters or leaves the window:

1. Update its frequency.
2. Update the match count if its frequency changes.
3. If all 26 positions match, record the index.

### Complexity

Time:

```text
O(n)
```

Auxiliary Space:

```text
O(1)
```

**Advantage:** Avoids repeatedly comparing all 26 frequency positions.

**Note:** This approach requires more careful frequency-update logic. Your current frequency-array approach is a good solution to master first.

---

# 9. Important Java Methods Used

| Method | Purpose |
|---|---|
| `charAt(i)` | Returns the character at index i |
| `length()` | Returns the length of a string |
| `Arrays.equals(a,b)` | Checks whether two arrays contain equal elements |
| `ArrayList<>()` | Creates a dynamic list |
| `list.add(index)` | Adds an index to the result |
| `getOrDefault()` | Not used in this solution; commonly used with HashMaps |

### Understand Arrays.equals()

```java
Arrays.equals(freq,fr)
```

It checks every corresponding element.

Example:

```text
freq = [1,1,1,0]
fr   = [1,1,1,0]

Result = true
```

But:

```text
freq = [1,1,1,0]
fr   = [1,0,2,0]

Result = false
```

---

# 10. Common Mistakes to Avoid

| Mistake | Why it is wrong |
|---|---|
| Checking frequencies before the window reaches the required size | Compares incomplete windows |
| Removing the left character only when an anagram is found | Window becomes larger than the required size |
| Forgetting to decrease the outgoing character frequency | Old characters remain in the window |
| Forgetting `l++` | Left boundary never moves |
| Using `r-l` instead of `r-l+1` | Calculates the wrong window size |
| Comparing only character presence | Anagrams also require equal frequencies |
| Returning substring strings instead of indices | The problem asks for starting indices |

### Most Important Rule

Even when the current window is NOT an anagram:

```java
fr[s.charAt(l)-'a']--;
l++;
```

You must still remove the outgoing character and move the left pointer.

---

# 11. Edge Cases

| Input s | Input p | Expected Output | Reason |
|---|---|---|---|
| "a" | "a" | [0] | Single character |
| "a" | "b" | [] | Different characters |
| "ab" | "abc" | [] | p is longer |
| "abab" | "ab" | [0,1,2] | Overlapping anagrams |
| "aaaa" | "aa" | [0,1,2] | Repeated characters |
| "abcdef" | "xyz" | [] | No matching characters |

---

# 12. Complexity Analysis

Let:

```text
n = s.length()
m = p.length()
```

| Operation | Complexity |
|---|---|
| Create frequency arrays | O(1) |
| Build frequency of p | O(m) |
| Traverse s | O(n) |
| Compare frequency arrays | O(26) per window |
| Remove outgoing character | O(1) |
| Move pointers | O(1) |

### Final Complexity

**Time Complexity:**

```text
O(m + 26n) = O(n)
```

Since m <= n and the alphabet size is fixed.

**Auxiliary Space Complexity:**

```text
O(26) = O(1)
```

Two fixed-size arrays are used.

**Output Space:**

```text
O(n)
```

In the worst case, the result list can contain O(n) indices.

---

# 13. Difference Between LC 242 and LC 438

| Feature | LC 242 – Valid Anagram | LC 438 – Find All Anagrams |
|---|---|---|
| Input | Two complete strings | Two strings s and p |
| Goal | Check if strings are anagrams | Find all anagram positions |
| Frequency array | Yes | Yes |
| Sliding window | No | Yes |
| Two pointers | Not required | Yes |
| Output | Boolean | List of indices |

**Connection:** Both problems use character frequency counting. LC 438 adds the fixed-size sliding window pattern.

---

# 14. Interview Explanation

If an interviewer asks you to explain your solution:

"I use a fixed-size sliding window along with two frequency arrays.

First, I calculate the character frequencies of pattern p and store them in a frequency array of size 26.

Then I traverse string s using two pointers. The right pointer adds characters to the current window.

Whenever the window size becomes equal to the length of p, I compare the current window frequency array with the pattern frequency array.

If both arrays are equal, the current window is an anagram, so I add its starting index to the result list.

After checking, I remove the leftmost character from the window and move the left pointer forward.

Since the alphabet size is fixed at 26, the frequency comparison takes constant time. Therefore, the overall time complexity is O(n), with O(1) auxiliary space."

---

# 15. Pattern Recognition – When to Use This Approach?

Look for these clues in future problems:

- Find all substrings of a particular length.
- Check whether substrings are anagrams.
- Find permutations of a pattern inside another string.
- Maintain character frequencies while moving through a string.
- Find matching windows without repeatedly rebuilding substrings.

These clues often indicate:

**Fixed-Size Sliding Window + Frequency Counting**

---

# 16. Revision Checklist

- [ ] Understand what an anagram means.
- [ ] Understand why frequency arrays are used.
- [ ] Understand `character - 'a'`.
- [ ] Understand the purpose of `freq` and `fr`.
- [ ] Understand the left and right pointers.
- [ ] Understand `r-l+1`.
- [ ] Understand why the outgoing character must be removed.
- [ ] Understand `Arrays.equals()`.
- [ ] Dry-run LC 438 without looking at the solution.
- [ ] Try solving LC 438 again independently.

---

# 17. Git Commands

Add your two files to your existing LeetCode repository.

```bash
git add .
git commit -m "Add LeetCode 438 Find All Anagrams in a String"
git push origin main
```

---

**Final takeaway:**

The most important learning from this problem is not just frequency counting. It is learning how to maintain a fixed-size window by adding one character from the right and removing one character from the left.

Once this pattern is clear, many other sliding-window problems become easier.
