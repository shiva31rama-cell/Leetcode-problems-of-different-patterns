import java.util.*;

class BruteForce010 {
    private final Deque<Integer> values = new ArrayDeque<>();

    public void push(int value) {
        values.push(value);
    }

    public void pop() {
        if (values.isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        values.pop();
    }

    public int top() {
        if (values.isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return values.peek();
    }

    public int getMin() {
        if (values.isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        int minimum = Integer.MAX_VALUE;
        for (int value : values) {
            minimum = Math.min(minimum, value);
        }
        return minimum;
    }
}
