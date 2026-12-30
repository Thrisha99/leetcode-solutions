
/*
 * LeetCode 225: Implement Stack using Queues
 *
 * Problem:
 * Implement a Stack (LIFO) using only Queue operations.
 *
 * Stack follows:
 * LIFO - Last In, First Out
 *
 * Queue follows:
 * FIFO - First In, First Out
 *
 * Required Operations:
 * 1. push(int x)  - Insert element onto stack.
 * 2. pop()       - Remove and return top element.
 * 3. top()       - Return top element without removing it.
 * 4. empty()     - Check whether stack is empty.
 *
 * --------------------------------------------------
 * INPUT / OUTPUT
 * --------------------------------------------------
 *
 * Input:
 * ["MyStack", "push", "push", "top", "pop", "empty"]
 * [[], [1], [2], [], [], []]
 *
 * Output:
 * [null, null, null, 2, 2, false]
 *
 * Explanation:
 * push(1) -> Stack: [1]
 * push(2) -> Stack: [2, 1]
 * top()   -> 2
 * pop()   -> 2
 * empty() -> false
 *
 * --------------------------------------------------
 * EDGE CASES
 * --------------------------------------------------
 *
 * 1. Pop the only element.
 *    push(10), pop() -> 10
 *
 * 2. Top when only one element exists.
 *    push(5), top() -> 5
 *
 * 3. Push multiple elements.
 *    push(1), push(2), push(3)
 *    pop() -> 3
 *
 * 4. Check empty stack.
 *    empty() -> true
 *
 * 5. Push duplicate elements.
 *    push(4), push(4), pop() -> 4
 *
 * 6. Negative values.
 *    push(-1), push(-5), pop() -> -5
 *
 * Note:
 * LeetCode guarantees that pop() and top()
 * are called only when the stack is non-empty.
 *
 * ==================================================
 * APPROACH 1: USING TWO QUEUES (BRUTE FORCE)
 * ==================================================
 *
 * Idea:
 * Use two queues: q1 and q2.
 *
 * Push:
 * 1. Insert the new element into q2.
 * 2. Move all elements from q1 to q2.
 * 3. Swap q1 and q2.
 *
 * Pop:
 * Remove the front element from q1.
 *
 * Top:
 * Return the front element of q1.
 *
 * Empty:
 * Check whether q1 is empty.
 *
 * Pseudocode:
 *
 * PUSH(x):
 *     q2.offer(x)
 *
 *     while q1 is not empty:
 *         q2.offer(q1.poll())
 *
 *     swap(q1, q2)
 *
 * POP():
 *     return q1.poll()
 *
 * TOP():
 *     return q1.peek()
 *
 * EMPTY():
 *     return q1.isEmpty()
 *
 * Java Implementation:
 *
 * class MyStack {
 *
 *     Queue<Integer> q1 = new LinkedList<>();
 *     Queue<Integer> q2 = new LinkedList<>();
 *
 *     public void push(int x) {
 *         q2.offer(x);
 *
 *         while (!q1.isEmpty()) {
 *             q2.offer(q1.poll());
 *         }
 *
 *         Queue<Integer> temp = q1;
 *         q1 = q2;
 *         q2 = temp;
 *     }
 *
 *     public int pop() {
 *         return q1.poll();
 *     }
 *
 *     public int top() {
 *         return q1.peek();
 *     }
 *
 *     public boolean empty() {
 *         return q1.isEmpty();
 *     }
 * }
 *
 * Time Complexity:
 * push()  -> O(n)
 * pop()   -> O(1)
 * top()   -> O(1)
 * empty() -> O(1)
 *
 * Space Complexity:
 * O(n) - Two queues store n elements in total.
 *
 * ==================================================
 * APPROACH 2: USING ONE QUEUE (OPTIMAL)
 * ==================================================
 *
 * Idea:
 * Use a single queue and rearrange its elements
 * whenever a new element is inserted.
 *
 * After every push operation, ensure that the
 * newest element is at the front of the queue.
 *
 * Push:
 * 1. Insert x into the queue.
 * 2. Store the current queue size.
 * 3. Rotate the previous elements to the back.
 *
 * Pop:
 * Remove the front element.
 *
 * Top:
 * Return the front element.
 *
 * Empty:
 * Check whether the queue is empty.
 *
 * Pseudocode:
 *
 * PUSH(x):
 *     q.offer(x)
 *     size = q.size()
 *
 *     repeat size - 1 times:
 *         q.offer(q.poll())
 *
 * POP():
 *     return q.poll()
 *
 * TOP():
 *     return q.peek()
 *
 * EMPTY():
 *     return q.isEmpty()
 *
 * Java Implementation:
 */

import java.util.*;

class MyStack {

    Queue<Integer> q = new LinkedList<>();

    public MyStack() {

    }

    public void push(int x) {

        q.offer(x);

        int size = q.size();

        for (int i = 0; i < size - 1; i++) {
            q.offer(q.poll());
        }
    }

    public int pop() {
        return q.poll();
    }

    public int top() {
        return q.peek();
    }

    public boolean empty() {
        return q.isEmpty();
    }
}

/*
 * --------------------------------------------------
 * TIME AND SPACE COMPLEXITY
 * --------------------------------------------------
 *
 * push():
 * O(n)
 *
 * Because all previously inserted elements are
 * rotated once to move the newest element to front.
 *
 * pop():
 * O(1)
 *
 * Because removing the front element of a queue
 * takes constant time.
 *
 * top():
 * O(1)
 *
 * Because peek() directly accesses the front element.
 *
 * empty():
 * O(1)
 *
 * Because isEmpty() checks whether the queue is empty.
 *
 * Auxiliary Space:
 * O(1)
 *
 * Queue Storage:
 * O(n)
 *
 * Total Space Complexity:
 * O(n)
 *
 * --------------------------------------------------
 * COMPARISON
 * --------------------------------------------------
 *
 * Operation       Two Queues     One Queue
 * -------------------------------------------
 * push()          O(n)           O(n)
 * pop()           O(1)           O(1)
 * top()           O(1)           O(1)
 * empty()         O(1)           O(1)
 *
 * Number of Queues: 2              1
 *
 * --------------------------------------------------
 * FINAL CONCLUSION
 * --------------------------------------------------
 *
 * The one-queue approach is preferred because:
 *
 * 1. Uses only one queue.
 * 2. Maintains stack order after every push.
 * 3. Pop and top take O(1) time.
 * 4. Simple implementation.
 *
 * Important Concept:
 * Instead of making pop() expensive, we make
 * push() expensive by rotating the queue.
 */
