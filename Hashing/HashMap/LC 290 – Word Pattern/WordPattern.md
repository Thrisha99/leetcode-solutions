
# LC 290 - Word Pattern

**LeetCode:** https://leetcode.com/problems/word-pattern/

**Difficulty:** Easy

**Topics:** String, Hashing, HashMap, HashSet

**Pattern:** One-to-One Mapping / Bijective Mapping

---

# 1. Problem Statement

Given a pattern and a string s, find whether s follows
the same pattern.

Each character in the pattern must correspond to exactly
one word in the string.

The mapping must work in both directions.

### Example 1

Input:

pattern = "abba"
s = "dog cat cat dog"

Output:

true

Mapping:

a -> dog
b -> cat

### Example 2

Input:

pattern = "abba"
s = "dog cat cat fish"

Output:

false

Reason:

The character 'a' maps to both dog and fish.

### Example 3

Input:

pattern = "aaaa"
s = "dog cat cat dog"

Output:

false

Reason:

The same character 'a' maps to different words.

---

# 2. Important Logic of the Problem

## Main concept: Bijective Mapping

A bijective mapping means one-to-one correspondence.

There are TWO conditions.

### Condition 1: Character -> Word

One character must always represent the same word.

Example:

a -> dog
a -> cat

Invalid.

### Condition 2: Word -> Character

One word must always represent the same character.

Example:

a -> dog
b -> dog

Invalid.

Both conditions must be satisfied.

## Visual representation

VALID:

    a --------> dog
    b --------> cat
    c --------> fish

INVALID:

    a --------> dog
    b --------> dog

    Two different characters share one word.

INVALID:

    a --------> dog
    a --------> cat

    One character maps to two words.

---

# 3. Pattern Identification

**Pattern:** HashMap - One-to-One Mapping

The problem is not just about checking whether a character
maps consistently to a word.

It also checks whether a word has already been assigned
to another character.

Important observation:

Every character should have exactly one corresponding word,
and every word should have exactly one corresponding character.

### Mapping table

| Pattern character | Word | Valid? |
|---|---|---|
| a | dog | Yes |
| b | cat | Yes |
| b | cat | Yes |
| a | dog | Yes |

Result: true

---

# 4. Approach 1 - Brute Force

## Important logic

Compare every pair of positions.

For every pair i and j:

1. Check whether both pattern characters are equal.
2. Check whether both words are equal.
3. Both comparisons must agree.
4. If one is equal and the other is not, return false.

### Pseudocode

    for every i:
        for every j after i:

            sameCharacter = pattern[i] == pattern[j]
            sameWord = words[i].equals(words[j])

            if sameCharacter != sameWord:
                return false

    return true

### Complexity

Time: O(n^2)

Space: O(m) for the split word array.

n = number of pattern characters
m = length of the input sentence

---

# 5. Approach 2 - Your Original Code

## Your implementation's logic

Your code uses:

    Map<Character, String> map

It stores:

    Character -> Word

Example:

pattern = "abba"
s = "dog cat cat dog"

| Iteration | Character | Word | Action |
|---|---|---|---|
| 0 | a | dog | Insert a -> dog |
| 1 | b | cat | Insert b -> cat |
| 2 | b | cat | Existing mapping matches |
| 3 | a | dog | Existing mapping matches |

Result: true

## Limitation in your implementation

Your code does not check whether two different characters
are mapped to the same word.

### Counterexample

Input:

    pattern = "abba"
    s = "dog dog dog dog"

Execution:

| Iteration | Character | Word | Map action |
|---|---|---|---|
| 0 | a | dog | Insert a -> dog |
| 1 | b | dog | Insert b -> dog |
| 2 | b | dog | Existing mapping matches |
| 3 | a | dog | Existing mapping matches |

Your map:

    a -> dog
    b -> dog

Your code returns:

    true

Expected:

    false

Reason:

The word "dog" cannot represent both a and b.

### Conclusion

Your code checks only one direction:

    Character -> Word

It must also validate:

    Word -> Character

Your original implementation is not a correct solution
for all test cases.

---

# 6. Approach 3 - Two HashMaps (Optimal)

## Important logic

Create two maps:

    Map 1: Character -> Word
    Map 2: Word -> Character

Both maps together enforce one-to-one mapping.

### Visual example

Input:

    pattern = "abba"
    s = "dog cat cat dog"

Initial maps:

    charToWord = {}
    wordToChar = {}

Iteration 1:

    a -> dog

    charToWord:
    a -> dog

    wordToChar:
    dog -> a

Iteration 2:

    b -> cat

    charToWord:
    a -> dog
    b -> cat

    wordToChar:
    dog -> a
    cat -> b

Iteration 3:

    b -> cat

    Both existing mappings match.

    No inconsistency.

Iteration 4:

    a -> dog

    Both existing mappings match.

    No inconsistency.

Final result:

    true

## Algorithm

1. Split s into an array of words.
2. Compare word count with pattern length.
3. Create two HashMaps.
4. Traverse the pattern and words together.
5. Validate Character -> Word mapping.
6. Validate Word -> Character mapping.
7. Return false if either mapping is inconsistent.
8. Insert both mappings.
9. Return true after all positions are processed.

## Complexity

Time: O(n + m) average

Space: O(m + u)

- n = pattern length.
- m = sentence length.
- u = number of distinct pattern characters.

The two maps contain at most u entries each.
The split word array requires O(m) space.

---

# 7. Approach 4 - One HashMap + One HashSet

## Important logic

Instead of two maps, use:

    HashMap<Character, String>
    HashSet<String>

The HashMap stores:

    Character -> Word

The HashSet stores all words already assigned.

### Visual example

Input:

    pattern = "abba"
    s = "dog cat cat dog"

Initial:

    map = {}
    usedWords = {}

Iteration 1:

    a -> dog

    map:
    a -> dog

    usedWords:
    dog

Iteration 2:

    b -> cat

    map:
    a -> dog
    b -> cat

    usedWords:
    dog, cat

Iteration 3:

    b -> cat

    Existing mapping matches.

Iteration 4:

    a -> dog

    Existing mapping matches.

Output:

    true

### Invalid example

Input:

    pattern = "abba"
    s = "dog dog dog dog"

Iteration 1:

    a -> dog

    map:
    a -> dog

    usedWords:
    dog

Iteration 2:

    b -> dog

    b is new.

    But dog already exists in usedWords.

    Return false.

### Complexity

Time: O(n + m) average

Space: O(m + u)

---

# 8. Dry Run - Example 1: Valid Repeated Mapping

Input:

    pattern = "abba"
    s = "dog cat cat dog"

Split:

    words = ["dog", "cat", "cat", "dog"]

Initial:

    charToWord = {}
    wordToChar = {}

### Iteration 1

    i = 0
    ch = 'a'
    word = "dog"

Check:

    Is 'a' already present? No.
    Is "dog" already present? No.

Insert:

    a -> dog
    dog -> a

### Iteration 2

    i = 1
    ch = 'b'
    word = "cat"

Check:

    Is 'b' already present? No.
    Is "cat" already present? No.

Insert:

    b -> cat
    cat -> b

### Iteration 3

    i = 2
    ch = 'b'
    word = "cat"

Check:

    Is 'b' already present? Yes.

    Existing mapping = cat
    Current word = cat

    Match.

    Reverse mapping also matches.

Continue.

### Iteration 4

    i = 3
    ch = 'a'
    word = "dog"

Check:

    Is 'a' already present? Yes.

    Existing mapping = dog
    Current word = dog

    Match.

    Reverse mapping also matches.

Final maps:

    charToWord:
    a -> dog
    b -> cat

    wordToChar:
    dog -> a
    cat -> b

Output:

    true

---

# 9. Dry Run - Example 2: Same Character, Different Words

Input:

    pattern = "abba"
    s = "dog cat cat fish"

Split:

    words = ["dog", "cat", "cat", "fish"]

### Iteration 1

    a -> dog

Both maps updated.

### Iteration 2

    b -> cat

Both maps updated.

### Iteration 3

    b -> cat

Existing mapping matches.

### Iteration 4

    a -> fish

Existing mapping:

    a -> dog

Current mapping:

    a -> fish

Comparison:

    dog != fish

Therefore:

    return false

Visual:

    a -> dog
    a -> fish

One character cannot map to two different words.

Output:

    false

---

# 10. Dry Run - Example 3: Different Characters, Same Word

Input:

    pattern = "abba"
    s = "dog dog dog dog"

### Iteration 1

    a -> dog

Maps:

    charToWord:
    a -> dog

    wordToChar:
    dog -> a

### Iteration 2

    b -> dog

Check Character -> Word:

    b is not present.

Check Word -> Character:

    dog is already present.

Existing mapping:

    dog -> a

Current mapping:

    dog -> b

Comparison:

    a != b

Therefore:

    return false

Visual:

    a ----\
          > dog
    b ----/

Two characters cannot map to the same word.

Output:

    false

---

# 11. Dry Run - Example 4: Length Mismatch

Input:

    pattern = "abba"
    s = "dog cat cat"

Pattern length:

    4

Word count:

    3

Comparison:

    4 != 3

Return:

    false

The mapping loop is never executed.

---

# 12. Edge Cases

| Input pattern | Input string | Output | Reason |
|---|---|---|---|
| "a" | "dog" | true | Single mapping |
| "ab" | "dog cat" | true | Different mappings |
| "aa" | "dog dog" | true | Consistent repeated mapping |
| "aa" | "dog cat" | false | Same character, different words |
| "ab" | "dog dog" | false | Different characters, same word |
| "abba" | "dog cat cat dog" | true | Valid repeated mapping |
| "abba" | "dog cat cat fish" | false | Inconsistent mapping |
| "abba" | "dog cat cat" | false | Different lengths |
| "aaaa" | "dog dog dog dog" | true | All mappings consistent |

---

# 13. Important Java Concepts

| Method | Purpose | Return |
|---|---|---|
| split(" ") | Splits sentence into words | String[] |
| charAt(i) | Gets character at index i | char |
| containsKey(key) | Checks whether map has a key | boolean |
| get(key) | Gets value associated with key | Value or null |
| put(key, value) | Inserts or updates a mapping | Previous value or null |
| equals() | Compares String contents | boolean |
| HashMap | Stores key-value pairs | Map object |
| HashSet | Stores unique elements | Set object |

### Important comparison

For Strings:

    map.get(ch).equals(word)

For Character values:

    wordToChar.get(word) != ch

Remember:

- String content comparison uses equals().
- Character values can be compared using !=.

---

# 14. Complexity Comparison

Let:

n = pattern length
m = sentence length
u = distinct pattern characters

| Approach | Time | Space |
|---|---|---|
| Brute Force | O(n^2 + m) | O(m) |
| Your original code | O(n + m) average | O(m + u) |
| Two HashMaps | O(n + m) average | O(m + u) |
| HashMap + HashSet | O(n + m) average | O(m + u) |

### Best approach

Two HashMaps or one HashMap + one HashSet.

Both provide average O(n + m) time.

The original implementation has the same expected time complexity
but is logically incomplete.

---

# 15. Interview Explanation

"I split the input sentence into words and first verify
that the number of words equals the pattern length.

I use two HashMaps to maintain a one-to-one relationship.

The first map stores character-to-word mappings, while
the second stores word-to-character mappings.

At each index, I check whether either mapping already exists
and whether it matches the current pair.

If a mapping is inconsistent, I return false.
Otherwise, I insert both mappings.

If all positions are processed successfully, I return true.

The average time complexity is O(n + m), including
splitting the sentence, and the auxiliary space is O(m + u)."

---

# 16. Quick Revision

Problem:
LC 290 - Word Pattern

Pattern:
Hashing - Bijective Mapping

Main requirement:

    Character <-> Word

Two HashMaps:

    Character -> Word
    Word -> Character

Alternative:

    HashMap + HashSet

Important checks:

    Existing character must map to the same word.

    Existing word must map to the same character.

Optimal complexity:

    Time: O(n + m) average
    Space: O(m + u)

Most important mistake to remember:

Checking only Character -> Word is not sufficient.

---

# 17. Revision Checklist

- [ ] Understand one-to-one mapping.
- [ ] Understand why one HashMap is insufficient.
- [ ] Identify the missing reverse mapping in your original code.
- [ ] Dry run a valid example.
- [ ] Dry run same character with different words.
- [ ] Dry run different characters with the same word.
- [ ] Write the two-HashMap approach independently.
- [ ] Revise HashMap containsKey(), get(), and put().
- [ ] Explain complexity in an interview.

---

# 18. Git Commands

    git status

    git add Strings/Hashing/WordPattern/

    git commit -m "Add LC 290 Word Pattern"

    git push origin main
