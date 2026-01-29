
import java.util.*;

public class Assignment2Solver {

    // 1. Reverse a string using Stack
    public static String reverseString(String input) {
        Stack<Character> stack = new Stack<>();
        for (char c : input.toCharArray()) {
            stack.push(c);
        }
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }
        return reversed.toString();
    }

    // 2. Sort a stack using only another Stack
    public static void sortStack(Stack<Integer> stack) {
        Stack<Integer> auxStack = new Stack<>();
        while (!stack.isEmpty()) {
            int temp = stack.pop();
            while (!auxStack.isEmpty() && auxStack.peek() > temp) {
                stack.push(auxStack.pop());
            }
            auxStack.push(temp);
        }
        while (!auxStack.isEmpty()) {
            stack.push(auxStack.pop());
        }
    }

    // 3. Reverse the order of elements in a queue
    public static void reverseQueue(Queue<Integer> queue) {
        Stack<Integer> stack = new Stack<>();
        while (!queue.isEmpty()) {
            stack.push(queue.remove());
        }
        while (!stack.isEmpty()) {
            queue.add(stack.pop());
        }
    }

    // 4. Implement a priority queue (Smallest element first)
    public static void priorityQueueExample() {
        PriorityQueue<Integer> pq = new PriorityQueue<>(); // Default: smallest first
        pq.add(30);
        pq.add(10);
        pq.add(20);
        System.out.println("Priority Queue (Smallest Dequeued First):");
        while (!pq.isEmpty()) {
            System.out.print(pq.poll() + " ");
        }
        System.out.println();
    }

    // 5. Merge two sorted queues into a single sorted queue
    public static Queue<Integer> mergeSortedQueues(Queue<Integer> q1, Queue<Integer> q2) {
        Queue<Integer> merged = new LinkedList<>();
        while (!q1.isEmpty() && !q2.isEmpty()) {
            if (q1.peek() <= q2.peek()) {
                merged.add(q1.poll());
            } else {
                merged.add(q2.poll());
            }
        }
        while (!q1.isEmpty()) merged.add(q1.poll());
        while (!q2.isEmpty()) merged.add(q2.poll());
        return merged;
    }

    public static void main(String[] args) {
        // --- Testing All Questions ---

        System.out.println("Q1: Reversed String: " + reverseString("DataStructure"));

        Stack<Integer> s = new Stack<>();
        s.push(34); s.push(3); s.push(31); s.push(98);
        sortStack(s);
        System.out.println("Q2: Sorted Stack: " + s);

        Queue<Integer> q = new LinkedList<>(Arrays.asList(1, 2, 3, 4, 5));
        reverseQueue(q);
        System.out.println("Q3: Reversed Queue: " + q);

        System.out.print("Q4: "); priorityQueueExample();

        Queue<Integer> q1 = new LinkedList<>(Arrays.asList(1, 3, 5));
        Queue<Integer> q2 = new LinkedList<>(Arrays.asList(2, 4, 6));
        System.out.println("Q5: Merged Sorted Queues: " + mergeSortedQueues(q1, q2));
    }
}