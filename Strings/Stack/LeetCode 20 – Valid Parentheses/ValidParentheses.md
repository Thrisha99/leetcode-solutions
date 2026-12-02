
# LeetCode 20 – Valid Parentheses

**Difficulty:** Easy  
**Topics:** String, Stack  
**Pattern:** Stack – Last In, First Out (LIFO)  
**Language:** Java  
**Problem Link:** https://leetcode.com/problems/valid-parentheses/

---

# 1. Problem Statement

Given a string `s` containing only the following characters:

- `(` and `)`
- `{` and `}`
- `[` and `]`

Determine whether the input string is valid.

A string is valid if:

1. Every opening bracket has a corresponding closing bracket of the same type.
2. Every opening bracket must be closed in the correct order.
3. A closing bracket must match the most recent unmatched opening bracket.

## Examples

### Example 1

**Input:**
```text
s = "()"
```

**Output:**
```text
true
```

**Explanation:**

- `(` is opened.
- `)` correctly closes `(`.
- All brackets are matched.

### Example 2

**Input:**
```text
s = "()[]{}"
```

**Output:**
```text
true
```

**Explanation:**

All three pairs are correctly matched.

### Example 3

**Input:**
```text
s = "(]"
```

**Output:**
```text
false
```

**Explanation:**

The opening bracket is `(`, but the closing bracket is `]`.

They are different types.

### Example 4

**Input:**
```text
s = "([])"
```

**Output:**
```text
true
```

**Explanation:**

The inner square brackets close first, followed by the outer parentheses.

### Example 5

**Input:**
```text
s = "([)]"
```

**Output:**
```text
false
```

**Explanation:**

The opening order is:

```text
( [
```

Therefore, the closing order must be:

```text
] )
```

But the given string closes `)` before `]`.

The order is incorrect.

---

# 2. First Understand the Stack Data Structure

Since this is the first Stack problem, understand this concept before studying the code.

## What is a Stack?

A Stack is a linear data structure that follows:

**LIFO – Last In, First Out**

This means the last element inserted into the stack is the first element removed.

### Real-life example

Think about a stack of plates.

```text
       _______
      | Plate |  <- Top
      |_______|
      | Plate |
      |_______|
      | Plate |
      |_______|
```

When you add a plate, it goes on top.

When you remove a plate, the topmost plate is removed first.

This is exactly how a Stack works.

## Important Stack Operations

| Method | Meaning | Purpose |
|---|---|---|
| push() | Insert | Adds an element to the top |
| pop() | Remove | Removes the top element |
| peek() | View | Returns the top element without removing it |
| isEmpty() | Check | Checks whether the stack is empty |
| size() | Count | Returns the number of elements |

### Example of Stack Operations

Initially:

```text
Stack = Empty
```

Operation 1:

```java
stack.push('(');
```

Stack:

```text
    (
```

Operation 2:

```java
stack.push('[');
```

Stack:

```text
    [
    (
```

Operation 3:

```java
stack.peek();
```

Returns:

```text
[
```

The stack remains unchanged.

Operation 4:

```java
stack.pop();
```

Removes `[`.

Stack:

```text
    (
```

Operation 5:

```java
stack.isEmpty();
```

Returns:

```text
false
```

Because `(` is still present.

---

# 3. Why Do We Need a Stack for This Problem?

Consider:

```text
s = "([])"
```

When we read the string:

1. `(` is opened.
2. `[` is opened.
3. `]` must close `[`.
4. `)` must close `(`.

Notice something important:

The last opening bracket is `[`.

Therefore, it must be closed first.

This is exactly the LIFO property of a Stack.

**Key observation:**

Whenever we encounter an opening bracket, push it.

Whenever we encounter a closing bracket, check whether it matches the top opening bracket.

---

# 4. Opening and Closing Bracket Mapping

Memorize these three matching pairs.

| Opening bracket | Closing bracket |
|---|---|
| `(` | `)` |
| `{` | `}` |
| `[` | `]` |

The matching conditions in Java are:

```java
ch == ')' && l == '('

ch == '}' && l == '{'

ch == ']' && l == '['
```

Here:

- `ch` represents the current closing bracket.
- `l` represents the top opening bracket in the stack.

Both must form a valid pair.

---

# 5. Understand the Complete Algorithm

### Step 1: Create a Stack

```java
Stack<Character> stack = new Stack<>();
```

Creates a stack that stores characters.

Why Character?

Because we only need to store individual brackets, not complete strings.

### Step 2: Traverse the String

```java
for(int i=0; i<s.length(); i++){
    char ch = s.charAt(i);
}
```

We process every character from left to right.

Example:

```text
s = "([])"

i = 0 -> (
i = 1 -> [
i = 2 -> ]
i = 3 -> )
```

### Step 3: Identify Opening Brackets

```java
if(ch=='(' || ch=='{' || ch=='['){
    stack.push(ch);
}
```

If the current character is an opening bracket, push it onto the stack.

Example:

```text
ch = '('

Stack before:
Empty

Stack after:
(
```

### Step 4: Check Whether the Stack Is Empty

```java
if(stack.isEmpty()) return false;
```

This is important.

Consider:

```text
s = ")"
```

The first character is a closing bracket.

But there is no opening bracket available to match it.

If we directly call `peek()`, Java throws an EmptyStackException.

Therefore, we check whether the stack is empty first.

If it is empty, return false.

### Step 5: Read the Top Element

```java
char l = stack.peek();
```

`peek()` returns the most recently inserted element.

It does not remove that element.

Example:

```text
Stack:

    [
    (
```

`peek()` returns `[`.

### Step 6: Check Whether the Brackets Match

```java
if((ch==')' && l=='(') ||
   (ch=='}' && l=='{') ||
   (ch==']' && l=='[')){
    stack.pop();
}
```

There are three possible matching conditions.

If any one condition is true, the opening bracket matches the current closing bracket.

Therefore, remove the opening bracket using `pop()`.

### Step 7: Handle Invalid Matching

```java
else {
    return false;
}
```

If the current closing bracket does not match the top opening bracket, the string is invalid.

Return false immediately.

### Step 8: Check the Remaining Stack

```java
return stack.isEmpty();
```

After processing all characters:

- Empty stack means every opening bracket was matched.
- Non-empty stack means some opening brackets were never closed.

---

# 6. Complete Code Explanation

```java
import java.util.*;

class Solution {
    public boolean isValid(String s) {

        Stack<Character> stack = new Stack<>();

        for(int i=0; i<s.length(); i++){

            char ch = s.charAt(i);

            if(ch=='(' || ch=='{' || ch=='['){

                stack.push(ch);

            }
            else {

                if(stack.isEmpty()) return false;

                char l = stack.peek();

                if((ch==')' && l=='(') ||
                   (ch=='}' && l=='{') ||
                   (ch==']' && l=='[')){

                    stack.pop();

                }
                else {

                    return false;

                }
            }
        }

        return stack.isEmpty();
    }
}
```

---

# 7. Detailed Dry Run – Example 1

This is the most important dry run.

**Input:**

```text
s = "([])"
```

Initial setup:

```text
Stack = Empty
```

We process each character one by one.

## Iteration 1

```text
i = 0
ch = '('
```

Check:

```java
if(ch=='(' || ch=='{' || ch=='[')
```

Condition is TRUE.

Therefore:

```java
stack.push('(');
```

Stack:

```text
    (
```

Explanation:

`(` is an opening bracket, so it is inserted into the stack.

## Iteration 2

```text
i = 1
ch = '['
```

Check opening bracket condition.

Condition is TRUE.

Execute:

```java
stack.push('[');
```

Stack:

```text
    [
    (
```

Explanation:

`[` is inserted above `(`.

Now `[` is the top element.

## Iteration 3

```text
i = 2
ch = ']'
```

Check opening bracket condition.

Condition is FALSE.

We enter the `else` block.

First:

```java
if(stack.isEmpty()) return false;
```

Stack is not empty.

Next:

```java
char l = stack.peek();
```

Therefore:

```text
l = '['
ch = ']'
```

Now check:

```java
ch == ')' && l == '('
```

FALSE.

```java
ch == '}' && l == '{'
```

FALSE.

```java
ch == ']' && l == '['
```

TRUE.

Therefore:

```java
stack.pop();
```

The `[` is removed.

Stack:

```text
    (
```

Explanation:

`]` correctly closes `[`.

## Iteration 4

```text
i = 3
ch = ')'
```

Opening bracket condition is FALSE.

Enter `else`.

Check:

```java
stack.isEmpty()
```

FALSE because `(` is present.

Next:

```java
char l = stack.peek();
```

Therefore:

```text
l = '('
ch = ')'
```

Check matching conditions.

```java
ch == ')' && l == '('
```

TRUE.

Execute:

```java
stack.pop();
```

Stack becomes:

```text
Empty
```

Explanation:

`)` correctly closes `(`.

## After the Loop

All four characters have been processed.

Now execute:

```java
return stack.isEmpty();
```

Stack is empty.

Therefore:

```text
Output = true
```

### Complete Dry Run Table

| Iteration | i | ch | Operation | Stack |
|---|---:|---|---|---|
| 1 | 0 | `(` | Push | `(` |
| 2 | 1 | `[` | Push | `( [` |
| 3 | 2 | `]` | Match and pop | `(` |
| 4 | 3 | `)` | Match and pop | Empty |

**Final Output: true**

---

# 8. Detailed Dry Run – Example 2 (Invalid Order)

Input:

```text
s = "([)]"
```

Initial:

```text
Stack = Empty
```

### Iteration 1

```text
ch = '('
```

Opening bracket.

Push:

```text
Stack = (
```

### Iteration 2

```text
ch = '['
```

Opening bracket.

Push:

```text
Stack = ( [
```

### Iteration 3

```text
ch = ')'
```

Closing bracket.

Stack is not empty.

```text
l = '['
ch = ')'
```

Check:

```text
')' matches '('
```

But the top element is `[`.

No matching condition is true.

Execute:

```java
return false;
```

The algorithm stops immediately.

### Dry Run Table

| Iteration | Character | Operation | Stack |
|---|---|---|---|
| 1 | `(` | Push | `(` |
| 2 | `[` | Push | `( [` |
| 3 | `)` | Mismatch | `( [` |

**Final Output: false**

Important:

Even though the string contains all three types of brackets, the order is incorrect.

---

# 9. Detailed Dry Run – Example 3 (Closing Without Opening)

Input:

```text
s = ")"
```

Initial:

```text
Stack = Empty
```

### Iteration 1

```text
ch = ')'
```

It is not an opening bracket.

Enter `else`.

Execute:

```java
if(stack.isEmpty()) return false;
```

The stack is empty.

Therefore, return false immediately.

**Final Output: false**

Why?

A closing bracket cannot appear without a corresponding opening bracket.

---

# 10. Detailed Dry Run – Example 4 (Unclosed Opening Brackets)

Input:

```text
s = "((("
```

### Iteration 1

```text
ch = '('
```

Push.

Stack:

```text
(
```

### Iteration 2

```text
ch = '('
```

Push.

Stack:

```text
(
(
```

### Iteration 3

```text
ch = '('
```

Push.

Stack:

```text
(
(
(
```

All characters are processed.

Now:

```java
return stack.isEmpty();
```

The stack is not empty.

Therefore:

```text
Output = false
```

Why?

There are three opening brackets but no closing brackets.

---

# 11. Visual Summary of Stack Movement

Input:

```text
s = "([])"
```

```text
Read '('

    (
    ----

Read '['

    [
    (
    ----

Read ']'

    [
    (       -> Remove [
    ----

    (
    ----

Read ')'

    (       -> Remove (
    ----

Stack = EMPTY
```

Final result:

```text
true
```

Remember:

**Push when opening. Pop when correctly closing.**

---

# 12. Different Approaches

## Approach 1: Brute Force – Repeated Pair Removal

### Idea

Repeatedly remove adjacent matching bracket pairs.

Matching pairs:

```text
()
{}
[]
```

Example:

```text
s = "([])"
```

First remove:

```text
[]
```

Remaining:

```text
()
```

Remove again:

```text
""
```

If the string becomes empty, it is valid.

Otherwise, it is invalid.

### Example

```text
s = "([)]"
```

There are no adjacent matching pairs that can be removed to make the entire string empty.

Therefore, it is invalid.

### Complexity

Time Complexity:

```text
O(n²)
```

Repeated string replacement and scanning can take quadratic time.

Space Complexity:

```text
O(n)
```

Additional strings may be created during replacement.

**Limitation:** Repeated scanning and replacement are inefficient.

---

## Approach 2: Stack – Recommended

### Idea

1. Push every opening bracket.
2. For every closing bracket:
   - Check whether the stack is empty.
   - Check whether the top element matches.
   - Pop if it matches.
   - Return false otherwise.
3. Finally, check whether the stack is empty.

### Complexity

Time:

```text
O(n)
```

Space:

```text
O(n)
```

**Advantage:** Every character is processed once.

This is the standard optimal approach.

---

## Approach 3: Stack + HashMap

### Idea

Use a HashMap to store the relationship between closing and opening brackets.

Example:

```java
map.put(')', '(');
map.put('}', '{');
map.put(']', '[');
```

Whenever a closing bracket appears:

1. Check whether the stack is empty.
2. Check whether the top of the stack matches the mapped opening bracket.
3. Pop if it matches.
4. Otherwise, return false.

### Complexity

Time:

```text
O(n)
```

Space:

```text
O(n)
```

**Advantage:** The matching logic can be easier to extend if more bracket types are introduced.

**Note:** The HashMap is not necessary for this problem because there are only three bracket types.

---

# 13. Java Methods – Important for Interviews

| Method | Explanation | Example |
|---|---|---|
| `push(x)` | Inserts x at the top | `stack.push('(')` |
| `pop()` | Removes the top element | `stack.pop()` |
| `peek()` | Reads the top element | `stack.peek()` |
| `isEmpty()` | Checks whether stack is empty | `stack.isEmpty()` |
| `charAt(i)` | Returns character at index i | `s.charAt(0)` |
| `length()` | Returns string length | `s.length()` |

### Important Difference: peek() vs pop()

**peek():**

```java
stack.peek();
```

Returns the top element without removing it.

**pop():**

```java
stack.pop();
```

Returns and removes the top element.

Example:

```text
Stack:

    [
    (
```

After `peek()`:

```text
    [
    (
```

After `pop()`:

```text
    (
```

This distinction is important in Stack problems.

---

# 14. Common Mistakes

| Mistake | Why it is wrong | Correct idea |
|---|---|---|
| Calling peek() on an empty stack | Causes EmptyStackException | Check isEmpty() first |
| Comparing opening and closing brackets directly | Different characters | Check valid pairs |
| Using while instead of if for matching | Only one opening bracket is matched per closing bracket | Use if |
| Popping without checking the match | May remove the wrong bracket | Match first, then pop |
| Forgetting to return false on mismatch | Invalid strings may be accepted | Add mismatch handling |
| Forgetting final stack check | Unclosed brackets may remain | Return stack.isEmpty() |
| Ignoring bracket order | All bracket types can exist but still be invalid | Always compare with stack top |

---

# 15. Edge Cases

| Input | Expected Output | Reason |
|---|---|---|
| `"()"` | true | One valid pair |
| `"{}"` | true | One valid pair |
| `"[]"` | true | One valid pair |
| `"()[]{}"` | true | Multiple valid pairs |
| `"([])"` | true | Correct nesting |
| `"([{}])"` | true | Multiple nested pairs |
| `"(]"` | false | Wrong bracket type |
| `"([)]"` | false | Incorrect order |
| `")"` | false | Closing bracket without opening |
| `"((("` | false | Unclosed opening brackets |
| `"(()"` | false | One opening bracket remains |

---

# 16. Complexity Analysis

Let:

```text
n = s.length()
```

### Time Complexity

The for loop traverses the string exactly once.

Each character requires constant-time stack operations.

Therefore:

```text
O(n)
```

### Auxiliary Space Complexity

In the worst case:

```text
s = "((((("
```

Every character gets pushed into the stack.

Therefore:

```text
O(n)
```

### Final Complexity

| Complexity | Value |
|---|---|
| Time | O(n) |
| Auxiliary Space | O(n) |

This is optimal for the problem because we need to inspect every character.

---

# 17. Difference Between Stack and Two Pointers

| Feature | Stack | Two Pointers |
|---|---|---|
| Main idea | LIFO | Two indices |
| Variables | Stack operations | left and right |
| Typical use | Matching brackets, undo operations | Palindromes, pair searching |
| Memory | Often O(n) | Often O(1) |
| Example | Valid Parentheses | Valid Palindrome |

**Important:** Don't force two pointers into every string problem. Some problems naturally require a Stack.

---

# 18. Pattern Recognition – When Should You Use Stack?

Look for these problem descriptions:

- Matching opening and closing brackets.
- Checking correct nesting.
- Finding the next greater element.
- Removing adjacent duplicates.
- Undo and redo operations.
- Evaluating expressions.
- Reversing elements using LIFO.
- Maintaining recently encountered elements.

These are common indications that a Stack may be useful.

---

# 19. Interview Explanation

If an interviewer asks you to explain your solution:

"I use a Stack because the problem requires brackets to close in the reverse order of their opening.

I traverse the string from left to right.

Whenever I encounter an opening bracket, I push it onto the stack.

Whenever I encounter a closing bracket, I first check whether the stack is empty. If it is empty, the string is invalid.

Otherwise, I check the top element using peek() and verify whether it matches the current closing bracket.

If it matches, I pop the opening bracket. If it does not match, I return false.

After processing the complete string, I check whether the stack is empty. If it is empty, all brackets are correctly matched, so I return true.

The time complexity is O(n), and the auxiliary space complexity is O(n)."

---

# 20. Revision Checklist

### Stack Fundamentals

- [ ] Understand what a Stack is.
- [ ] Understand LIFO.
- [ ] Understand push().
- [ ] Understand pop().
- [ ] Understand peek().
- [ ] Understand isEmpty().
- [ ] Understand why Stack is useful for bracket matching.

### Problem Logic

- [ ] Identify opening brackets.
- [ ] Push opening brackets.
- [ ] Identify closing brackets.
- [ ] Check whether the stack is empty.
- [ ] Match the top opening bracket.
- [ ] Pop only after a correct match.
- [ ] Return false for mismatches.
- [ ] Check the stack after the loop.

### Practice

- [ ] Dry-run `"([])"`.
- [ ] Dry-run `"([)]"`.
- [ ] Dry-run `")"`.
- [ ] Dry-run `"((("`.
- [ ] Write the solution without looking at notes.
- [ ] Explain the solution in an interview.

---

# 21. Final Quick Revision Sheet

```text
PROBLEM:
LeetCode 20 – Valid Parentheses

PATTERN:
Stack – LIFO

DATA STRUCTURE:
Stack<Character>

MAIN METHODS:
push()
pop()
peek()
isEmpty()

LOGIC:

Opening bracket:
    Push into stack.

Closing bracket:
    If stack is empty:
        Return false.

    Read top element.

    If matching:
        Pop.
    Else:
        Return false.

After loop:
    Return stack.isEmpty().

TIME:
O(n)

AUXILIARY SPACE:
O(n)

MOST IMPORTANT CONCEPT:
The last opening bracket must be
the first one to close.
```

---

# 22. Git Commands

Navigate to your LeetCode repository:

```bash
cd "C:\Users\Thrisha G V\OneDrive\Documents\leetcode-solutions"
```

Check your files:

```bash
git status
```

Add the two files:

```bash
git add .
```

Commit:

```bash
git commit -m "Add LeetCode 20 Valid Parentheses"
```

Push:

```bash
git push origin main
```

---

**Final learning takeaway:**

LC 20 is your foundation for Stack problems. Make sure you understand why we push opening brackets, why we compare against the top element, and why the final stack must be empty.

Do not just memorize the code. The key concept is **LIFO and correct nesting**.
