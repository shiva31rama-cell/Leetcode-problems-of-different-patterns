import java.util.*;

class BruteForce048 {
    private final List<String> words = new ArrayList<>();

    public void insert(String word) {
        words.add(word);
    }

    public int countPrefix(String prefix) {
        int count = 0;
        for (String word : words) {
            if (word.startsWith(prefix)) count++;
        }
        return count;
    }

    public boolean deleteOne(String word) {
        return words.remove(word);
    }
}
