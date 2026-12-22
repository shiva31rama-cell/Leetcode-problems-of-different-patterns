import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<List<String>> groupAnagrams(String[] words) {
        Map<String, List<String>> groupsByKey = new HashMap<>();

        for (String word : words) {
            char[] characters = word.toCharArray();
            Arrays.sort(characters);
            String key = new String(characters);

            groupsByKey
                .computeIfAbsent(key, ignored -> new ArrayList<>())
                .add(word);
        }

        return new ArrayList<>(groupsByKey.values());
    }
}
