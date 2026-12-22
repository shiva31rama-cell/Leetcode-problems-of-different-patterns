import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class BruteForce077 {
    public List<List<String>> groupAnagrams(String[] words) {
        boolean[] grouped = new boolean[words.length];
        List<List<String>> result = new ArrayList<>();

        for (int first = 0; first < words.length; first++) {
            if (grouped[first]) {
                continue;
            }

            List<String> group = new ArrayList<>();
            group.add(words[first]);
            grouped[first] = true;

            char[] firstKey = words[first].toCharArray();
            Arrays.sort(firstKey);

            for (int second = first + 1; second < words.length; second++) {
                if (grouped[second]) {
                    continue;
                }

                char[] secondKey = words[second].toCharArray();
                Arrays.sort(secondKey);

                if (Arrays.equals(firstKey, secondKey)) {
                    group.add(words[second]);
                    grouped[second] = true;
                }
            }

            result.add(group);
        }

        return result;
    }
}
