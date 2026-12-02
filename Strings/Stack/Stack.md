
# STACK – COMPLETE DSA NOTES (JAVA)

**Topic:** Data Structures and Algorithms  
**Data Structure:** Stack  
**Language:** Java  
**Principle:** LIFO – Last In, First Out  
**Level:** Beginner to Interview Preparation

---

# 1. WHAT IS A STACK?

A Stack is a linear data structure in which insertion and deletion
of elements happen from only one end, called the TOP.

It follows the principle:

**LIFO – Last In, First Out**

This means the element inserted last will be removed first.

### Real-Life Example: Stack of Plates

Imagine plates arranged one above another.

```text
       _________
      | Plate 4 |  <- TOP (Last inserted)
      |_________|
      | Plate 3 |
      |_________|
      | Plate 2 |
      |_________|
      | Plate 1 |
      |_________|
```

If you want to remove a plate, you must remove Plate 4 first.

You cannot directly remove Plate 1 without removing the plates above it.

This is how a Stack works.

### Important Terms

| Term | Meaning |
|---|---|
| Stack | Linear data structure |
| TOP | Position of the latest inserted element |
| Push | Insert an element |
| Pop | Remove the top element |
| Peek | View the top element |
| LIFO | Last In, First Out |
| Underflow | Trying to remove from an empty stack |
| Overflow | Trying to insert into a full fixed-capacity stack |

---

# 2. UNDERSTANDING LIFO

LIFO means:

**Last In, First Out**

Consider inserting these elements:

```text
Push(10)
Push(20)
Push(30)
```

Stack:

```text
       TOP
        |
      | 30 |
      |----|
      | 20 |
      |----|
      | 10 |
      |____|
```

Now perform:

```text
Pop()
```

The element 30 is removed.

Stack becomes:

```text
       TOP
        |
      | 20 |
      |----|
      | 10 |
      |____|
```

Next:

```text
Pop()
```

20 is removed.

Next:

```text
Pop()
```

10 is removed.

Removal order:

```text
30 -> 20 -> 10
```

Insertion order:

```text
10 -> 20 -> 30
```

This reverse order is the LIFO principle.

---

# 3. BASIC STACK OPERATIONS

There are five important operations.

## 3.1 PUSH – Insert an Element

Push adds an element to the top of the stack.

Example:

```java
stack.push(10);
stack.push(20);
stack.push(30);
```

Stack:

```text
      TOP
       |
     | 30 |
     |----|
     | 20 |
     |----|
     | 10 |
     |____|
```

Time Complexity:

O(1)

## 3.2 POP – Remove the Top Element

Pop removes the top element.

```java
stack.pop();
```

Before:

```text
     | 30 | <- TOP
     |----|
     | 20 |
     |----|
     | 10 |
     |____|
```

After:

```text
     | 20 | <- TOP
     |----|
     | 10 |
     |____|
```

Removed element = 30

Time Complexity:

O(1)

Important:

Calling pop() on an empty Stack causes an EmptyStackException.

Always check:

```java
if(!stack.isEmpty()){
    stack.pop();
}
```

## 3.3 PEEK – View the Top Element

Peek returns the top element without removing it.

```java
stack.peek();
```

Example:

```text
     | 30 | <- TOP
     |----|
     | 20 |
     |----|
     | 10 |
     |____|
```

```java
int x = stack.peek();
```

Output:

```text
30
```

The stack remains unchanged.

Time Complexity:

O(1)

Important:

peek() does not remove the element.

pop() removes the element.

## 3.4 ISEMPTY – Check Whether Stack Is Empty

```java
stack.isEmpty();
```

Returns:

- true if the stack contains no elements.
- false if at least one element exists.

Example:

```java
Stack<Integer> stack = new Stack<>();

System.out.println(stack.isEmpty());
```

Output:

```text
true
```

After:

```java
stack.push(10);
```

Output:

```text
false
```

Time Complexity:

O(1)

## 3.5 SIZE – Number of Elements

```java
stack.size();
```

Example:

```java
stack.push(10);
stack.push(20);
stack.push(30);

System.out.println(stack.size());
```

Output:

```text
3
```

Time Complexity:

O(1)

---

# 4. STACK VISUALIZATION – COMPLETE OPERATION

Consider:

```text
Push(10)
Push(20)
Push(30)
Peek()
Pop()
Push(40)
Pop()
```

### Step 1: Push(10)

```text
   TOP
    |
   10
```

### Step 2: Push(20)

```text
   TOP
    |
   20
   10
```

### Step 3: Push(30)

```text
   TOP
    |
   30
   20
   10
```

### Step 4: Peek()

Returns:

```text
30
```

Stack remains:

```text
   30
   20
   10
```

### Step 5: Pop()

Removes 30.

```text
   20
   10
```

### Step 6: Push(40)

```text
   40
   20
   10
```

### Step 7: Pop()

Removes 40.

Final Stack:

```text
   20
   10
```

---

# 5. STACK IMPLEMENTATION IN JAVA

Java provides different ways to implement a Stack.

The commonly used options are:

1. Stack class
2. ArrayDeque
3. Array implementation
4. LinkedList implementation

For learning the basic Stack operations, start with Java's Stack class.

## 5.1 Using Stack Class

Import:

```java
import java.util.Stack;
```

Create:

```java
Stack<Integer> stack = new Stack<>();
```

Why Integer?

Because this stack stores integer values.

For characters:

```java
Stack<Character> stack = new Stack<>();
```

For strings:

```java
Stack<String> stack = new Stack<>();
```

### Complete Example

```java
import java.util.*;

class Main {
    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println(stack);

        System.out.println(stack.peek());

        stack.pop();

        System.out.println(stack);

        System.out.println(stack.isEmpty());

        System.out.println(stack.size());
    }
}
```

Output:

```text
[10, 20, 30]
30
[10, 20]
false
2
```

Note:

Java's Stack class extends Vector. It is synchronized and is generally not the preferred choice for modern single-threaded stack usage.

For most new Java code, ArrayDeque is preferred.

---

# 6. STACK USING ARRAYDEQUE (RECOMMENDED IN JAVA)

ArrayDeque is a resizable-array implementation of the Deque interface.

It can be used as a Stack.

Import:

```java
import java.util.ArrayDeque;
import java.util.Deque;
```

Create:

```java
Deque<Integer> stack = new ArrayDeque<>();
```

Operations:

| Stack operation | ArrayDeque method |
|---|---|
| Push | push() |
| Pop | pop() |
| Peek | peek() |
| Empty check | isEmpty() |
| Size | size() |

Example:

```java
import java.util.*;

class Main {
    public static void main(String[] args) {

        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println(stack.peek());

        System.out.println(stack.pop());

        System.out.println(stack.peek());
    }
}
```

Output:

```text
30
30
20
```

Important:

ArrayDeque does not allow null elements.

It is usually the preferred Java implementation for a stack when you do not need legacy Stack-specific behavior.

---

# 7. STACK USING ARRAY – MANUAL IMPLEMENTATION

A Stack can also be implemented using an array.

We maintain a variable called TOP.

Initially:

```java
int top = -1;
```

Why -1?

Because the stack is empty and no valid array index is occupied.

### Push Operation

```java
arr[++top] = value;
```

First increment top, then insert the element.

### Pop Operation

```java
int removed = arr[top--];
```

Read the top element, then decrease top.

### Peek Operation

```java
arr[top];
```

Returns the top element.

### Complete Implementation

```java
class StackImplementation {

    int[] arr;
    int top;
    int capacity;

    StackImplementation(int size) {
        arr = new int[size];
        capacity = size;
        top = -1;
    }

    void push(int value) {

        if(top == capacity - 1) {
            System.out.println("Stack Overflow");
            return;
        }

        arr[++top] = value;
    }

    int pop() {

        if(top == -1) {
            System.out.println("Stack Underflow");
            return -1;
        }

        return arr[top--];
    }

    int peek() {

        if(top == -1) {
            System.out.println("Stack is Empty");
            return -1;
        }

        return arr[top];
    }

    boolean isEmpty() {
        return top == -1;
    }

    int size() {
        return top + 1;
    }
}
```

### Understanding the Variables

| Variable | Purpose |
|---|---|
| arr | Stores stack elements |
| top | Tracks the top index |
| capacity | Maximum array capacity |

### Complexity

| Operation | Time |
|---|---|
| Push | O(1) |
| Pop | O(1) |
| Peek | O(1) |
| isEmpty | O(1) |
| Size | O(1) |

Space Complexity:

O(n), where n is the array capacity.

Note:

A fixed-size array can overflow when full. A dynamically growing array can resize when needed.

---

# 8. STACK USING LINKED LIST

A Stack can also be implemented using a Linked List.

Each node contains:

- Data
- Reference to the next node

The top pointer refers to the first node.

Example:

```text
TOP
 |
 v
[30 | next] -> [20 | next] -> [10 | null]
```

Push:

Insert a new node at the beginning.

Pop:

Remove the first node.

Peek:

Read the first node's data.

All three operations take O(1) time.

### Comparison

| Implementation | Push | Pop | Space |
|---|---|---|---|
| Fixed Array | O(1) | O(1) | O(n) |
| Dynamic Array | Amortized O(1) | O(1) | O(n) |
| Linked List | O(1) | O(1) | O(n) |

---

# 9. STACK UNDERFLOW AND OVERFLOW

## Underflow

Underflow occurs when we try to remove an element from an empty stack.

Example:

```java
Stack<Integer> stack = new Stack<>();

stack.pop();
```

This throws:

```text
EmptyStackException
```

Prevention:

```java
if(!stack.isEmpty()){
    stack.pop();
}
```

## Overflow

Overflow occurs when an insertion is attempted in a full fixed-capacity stack.

Example:

Suppose capacity = 3.

```text
Push(10)
Push(20)
Push(30)
Push(40)
```

The fourth insertion cannot fit into the fixed-size array.

Prevention:

```java
if(top == capacity - 1){
    System.out.println("Stack Overflow");
}
```

Important:

Java's Stack class and ArrayDeque can grow dynamically, so fixed-capacity overflow is mainly relevant to manual fixed-array implementations.

---

# 10. WHY AND WHEN TO USE STACK?

A Stack is useful when a problem requires:

1. Last inserted element to be processed first.
2. Matching nested elements.
3. Remembering previous elements.
4. Reversing the order of elements.
5. Backtracking.
6. Processing expressions.
7. Maintaining previous values until a condition is satisfied.

### Common Real-Life Applications

| Application | How Stack Is Used |
|---|---|
| Undo operation | Reverts the most recent action |
| Browser history | Returns to previous page |
| Function calls | Manages function execution |
| Expression evaluation | Processes operators and operands |
| Bracket matching | Matches opening and closing brackets |
| Backtracking | Returns to the previous state |
| DFS | Tracks nodes to explore |
| Text editor | Stores undo/redo history |

---

# 11. IMPORTANT STACK PATTERNS IN DSA

Stack is not just one type of problem.

There are several important patterns.

## Pattern 1: Matching Brackets

Purpose:

Check whether brackets are correctly opened and closed.

Logic:

```text
Opening -> Push

Closing -> Compare with top

If matching -> Pop

If not matching -> Invalid
```

Problems:

- LeetCode 20 – Valid Parentheses
- LeetCode 921 – Minimum Add to Make Parentheses Valid
- LeetCode 1249 – Minimum Remove to Make Valid Parentheses
- LeetCode 32 – Longest Valid Parentheses

## Pattern 2: Monotonic Stack

A Monotonic Stack maintains elements in increasing or decreasing order.

Two common types:

### Increasing Monotonic Stack

Elements are maintained in increasing order from bottom to top.

### Decreasing Monotonic Stack

Elements are maintained in decreasing order from bottom to top.

Why use it?

To efficiently find:

- Next Greater Element
- Next Smaller Element
- Previous Greater Element
- Previous Smaller Element

Problems:

- LeetCode 496 – Next Greater Element I
- LeetCode 503 – Next Greater Element II
- LeetCode 739 – Daily Temperatures
- LeetCode 901 – Online Stock Span
- LeetCode 84 – Largest Rectangle in Histogram

## Pattern 3: Expression Evaluation

Used for:

- Infix expressions
- Prefix expressions
- Postfix expressions
- Arithmetic evaluation
- Operator precedence

Problems:

- LeetCode 150 – Evaluate Reverse Polish Notation
- LeetCode 224 – Basic Calculator
- LeetCode 227 – Basic Calculator II

## Pattern 4: Stack for String Processing

Used when we need to:

- Remove adjacent duplicates.
- Cancel matching characters.
- Process nested structures.
- Build a result while removing invalid elements.

Problems:

- LeetCode 1047 – Remove All Adjacent Duplicates In String
- LeetCode 1544 – Make The String Great
- LeetCode 1209 – Remove All Adjacent Duplicates in String II

## Pattern 5: Simulation and Design

Used when we need to implement a data structure or simulate a sequence of operations.

Problems:

- LeetCode 155 – Min Stack
- LeetCode 225 – Implement Stack using Queues
- LeetCode 232 – Implement Queue using Stacks
- LeetCode 1441 – Build an Array With Stack Operations

---

# 12. STACK VS QUEUE

Both are linear data structures, but their removal order is different.

## Stack

Follows:

LIFO – Last In, First Out.

Example:

```text
Insert: 10, 20, 30

Remove order:
30, 20, 10
```

## Queue

Follows:

FIFO – First In, First Out.

Example:

```text
Insert: 10, 20, 30

Remove order:
10, 20, 30
```

### Comparison

| Feature | Stack | Queue |
|---|---|---|
| Principle | LIFO | FIFO |
| Insertion | Top | Rear |
| Deletion | Top | Front |
| Main operations | push, pop | offer, poll |
| Common use | Bracket matching | Scheduling |
| Traversal | LIFO order | FIFO order |

Remember:

Stack = Last element first.

Queue = First element first.

---

# 13. STACK VS ARRAYLIST

| Feature | Stack | ArrayList |
|---|---|---|
| Data structure | LIFO | Dynamic array |
| Insertion | Usually at top | Any index |
| Removal | Top element | Any index |
| Access | Mainly top | Index-based |
| Common use | Matching and backtracking | General storage |

A Stack restricts the main operations to the top.

An ArrayList allows direct index-based access.

---

# 14. IMPORTANT TIME AND SPACE COMPLEXITIES

For a standard Stack:

| Operation | Time Complexity |
|---|---|
| Push | O(1) amortized for dynamic arrays |
| Pop | O(1) |
| Peek | O(1) |
| isEmpty | O(1) |
| Size | O(1) |
| Search | O(n) |

Space Complexity:

O(n)

Where n is the number of elements stored.

For an ArrayDeque, push, pop, and peek at the stack end are amortized O(1) or O(1) as appropriate; occasional resizing can make an individual insertion O(n).

---

# 15. IMPORTANT JAVA STACK METHODS

| Method | Description |
|---|---|
| push(x) | Inserts x |
| pop() | Removes and returns top |
| peek() | Returns top without removal |
| empty() | Checks if Stack is empty |
| isEmpty() | Inherited collection method to check emptiness |
| size() | Number of elements |
| search(x) | Returns 1-based position from the top, or -1 |

Example:

```java
Stack<Integer> stack = new Stack<>();

stack.push(10);
stack.push(20);
stack.push(30);

System.out.println(stack.search(20));
```

Output:

```text
2
```

Because 20 is two positions below the top element 30.

Note:

For ArrayDeque, use isEmpty(), size(), push(), pop(), and peek(). It does not provide Stack's search() method.

---

# 16. COMMON STACK MISTAKES

| Mistake | Correction |
|---|---|
| Calling pop() on an empty stack | Check isEmpty() |
| Calling peek() on an empty stack | Check isEmpty() |
| Confusing peek() and pop() | Peek reads; pop removes |
| Assuming Stack is FIFO | Stack follows LIFO |
| Forgetting to pop after a match | Remove the matched opening element |
| Pushing closing brackets | Push only opening brackets in matching problems |
| Ignoring remaining stack elements | Check whether stack is empty at the end |
| Using Stack when direct array access is needed | Choose a suitable data structure |

---

# 17. IMPORTANT INTERVIEW QUESTIONS

### Basic Questions

1. What is a Stack?
2. What is LIFO?
3. What is the TOP of a Stack?
4. What are push() and pop()?
5. What is the difference between peek() and pop()?
6. What is Stack underflow?
7. What is Stack overflow?
8. What is the time complexity of push()?
9. How can a Stack be implemented?
10. What is the difference between Stack and Queue?

### Intermediate Questions

1. How do you reverse a string using Stack?
2. How do you check balanced parentheses?
3. How do you implement Stack using an array?
4. How do you implement Stack using a Linked List?
5. What is a Monotonic Stack?
6. What is Next Greater Element?
7. How do you evaluate a postfix expression?
8. How do you implement a Min Stack?
9. How can a Queue be implemented using Stacks?
10. What is the difference between Stack and Recursion?

### Advanced Questions

1. Explain the Monotonic Stack pattern.
2. Solve Largest Rectangle in Histogram.
3. Solve Daily Temperatures.
4. Explain the Min Stack design.
5. Explain expression conversion and evaluation.
6. Explain how the call stack works in recursion.

---

# 18. STACK PRACTICE ROADMAP – LEETCODE

Follow this sequence to learn Stack pattern by pattern.

## Level 1 – Stack Fundamentals

| Order | Problem | LeetCode | Difficulty |
|---|---|---:|---|
| 1 | Valid Parentheses | 20 | Easy |
| 2 | Implement Stack using Queues | 225 | Easy |
| 3 | Implement Queue using Stacks | 232 | Easy |
| 4 | Min Stack | 155 | Medium |

## Level 2 – String Processing with Stack

| Order | Problem | LeetCode | Difficulty |
|---|---|---:|---|
| 5 | Remove All Adjacent Duplicates In String | 1047 | Easy |
| 6 | Make The String Great | 1544 | Easy |
| 7 | Minimum Add to Make Parentheses Valid | 921 | Medium |
| 8 | Minimum Remove to Make Valid Parentheses | 1249 | Medium |

## Level 3 – Monotonic Stack

| Order | Problem | LeetCode | Difficulty |
|---|---|---:|---|
| 9 | Next Greater Element I | 496 | Easy |
| 10 | Next Greater Element II | 503 | Medium |
| 11 | Daily Temperatures | 739 | Medium |
| 12 | Online Stock Span | 901 | Medium |

## Level 4 – Advanced Stack

| Order | Problem | LeetCode | Difficulty |
|---|---|---:|---|
| 13 | Evaluate Reverse Polish Notation | 150 | Medium |
| 14 | Basic Calculator II | 227 | Medium |
| 15 | Largest Rectangle in Histogram | 84 | Hard |
| 16 | Maximal Rectangle | 85 | Hard |

---

# 19. QUICK REVISION SHEET

```text
STACK

Definition:
Linear data structure.

Principle:
LIFO – Last In, First Out.

Top:
The end where insertion and deletion happen.

Operations:

push()     -> Insert
pop()      -> Remove top
peek()     -> View top
isEmpty()  -> Check empty
size()     -> Number of elements

Time Complexity:

Push       -> O(1) amortized
Pop        -> O(1)
Peek       -> O(1)
isEmpty    -> O(1)
Size       -> O(1)
Search     -> O(n)

Space:
O(n)

Implementations:

1. Stack class
2. ArrayDeque
3. Array
4. Linked List

Common Patterns:

1. Bracket Matching
2. Monotonic Stack
3. Expression Evaluation
4. String Processing
5. Simulation
6. Backtracking

Important Rule:

LAST IN = FIRST OUT
```

---

# 20. SELF-ASSESSMENT CHECKLIST

## Concepts

- [ ] I understand what a Stack is.
- [ ] I understand LIFO.
- [ ] I can explain TOP.
- [ ] I understand push().
- [ ] I understand pop().
- [ ] I understand peek().
- [ ] I understand isEmpty().
- [ ] I understand underflow and overflow.
- [ ] I understand Stack implementation using arrays.
- [ ] I understand Stack implementation using Linked Lists.
- [ ] I understand ArrayDeque in Java.
- [ ] I can explain Stack vs Queue.

## Problem-Solving

- [ ] I can identify when Stack is useful.
- [ ] I can solve bracket matching problems.
- [ ] I can use Stack for string processing.
- [ ] I understand the basic idea of Monotonic Stack.
- [ ] I can dry-run Stack operations.
- [ ] I can explain the complexity of Stack problems.

---

# FINAL TAKEAWAY

A Stack is one of the most important data structures in DSA.

Its foundation is simple:

**LIFO – Last In, First Out.**

But this simple principle is used in many important interview problems:

- Valid Parentheses
- Min Stack
- Next Greater Element
- Daily Temperatures
- Largest Rectangle in Histogram
- Expression Evaluation
- Undo and Redo
- Depth First Search

Master the basic operations first. Then learn bracket matching, string processing, and finally Monotonic Stack.

Do not rush into advanced problems before understanding how push(), pop(), peek(), and isEmpty() work.
