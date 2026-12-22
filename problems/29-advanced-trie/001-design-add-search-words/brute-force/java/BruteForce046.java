import java.util.*;

class BruteForce046 {
    private final List<String> words = new ArrayList<>();

    public void addWord(String word) {
        words.add(word);
    }

    public boolean search(String pattern) {
        for (String word : words) {
            if (word.length() != pattern.length()) continue;

            boolean matches = true;
            for (int index = 0; index < pattern.length(); index++) {
                if (pattern.charAt(index) != '.'
                    && pattern.charAt(index) != word.charAt(index)) {
                    matches = false;
                    break;
                }
            }
            if (matches) return true;
        }
        return false;
    }
}
