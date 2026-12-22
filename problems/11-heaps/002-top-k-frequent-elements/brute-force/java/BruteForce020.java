import java.util.*;

class BruteForce020 {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int value : nums) {
            frequency.put(value, frequency.getOrDefault(value, 0) + 1);
        }

        List<Map.Entry<Integer, Integer>> entries =
            new ArrayList<>(frequency.entrySet());

        entries.sort((first, second) ->
            Integer.compare(second.getValue(), first.getValue())
        );

        int[] answer = new int[k];
        for (int index = 0; index < k; index++) {
            answer[index] = entries.get(index).getKey();
        }
        return answer;
    }
}
