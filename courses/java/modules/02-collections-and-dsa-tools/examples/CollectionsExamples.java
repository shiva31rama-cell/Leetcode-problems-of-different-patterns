import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

public class CollectionsExamples {

    public static Map<Integer, Integer> frequencies(int[] numbers) {
        Map<Integer, Integer> countByValue = new HashMap<>();

        for (int value : numbers) {
            countByValue.put(
                value,
                countByValue.getOrDefault(value, 0) + 1
            );
        }

        return countByValue;
    }

    public static Set<Integer> uniqueValues(int[] numbers) {
        Set<Integer> unique = new HashSet<>();

        for (int value : numbers) {
            unique.add(value);
        }

        return unique;
    }

    public static List<Integer> sortedValues(int[] numbers) {
        List<Integer> values = new ArrayList<>();

        for (int value : numbers) {
            values.add(value);
        }

        values.sort(Integer::compareTo);
        return values;
    }

    public static void main(String[] args) {
        int[] numbers = {4, 2, 4, 1, 2, 4};

        System.out.println("Frequencies: " + frequencies(numbers));
        System.out.println("Unique values: " + uniqueValues(numbers));
        System.out.println("Sorted values: " + sortedValues(numbers));

        ArrayDeque<Integer> stack = new ArrayDeque<>();
        stack.push(10);
        stack.push(20);
        System.out.println("Stack top: " + stack.peek());
        System.out.println("Stack pop: " + stack.pop());

        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(10);
        queue.offer(20);
        System.out.println("Queue front: " + queue.peek());
        System.out.println("Queue poll: " + queue.poll());

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.add(7);
        minHeap.add(2);
        minHeap.add(5);
        System.out.println("Smallest item: " + minHeap.peek());

        PriorityQueue<Integer> maxHeap =
            new PriorityQueue<>((first, second) -> Integer.compare(second, first));
        maxHeap.addAll(Arrays.asList(7, 2, 5));
        System.out.println("Largest item: " + maxHeap.peek());
    }
}
