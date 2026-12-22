import java.util.*;

class BruteForce004 {
    public int lengthOfLongestSubstring(String text) {
        int bestLength = 0;

        for (int start = 0; start < text.length(); start++) {
            Set<Character> seen = new HashSet<>();

            for (int end = start; end < text.length(); end++) {
                char current = text.charAt(end);
                if (seen.contains(current)) {
                    break;
                }
                seen.add(current);
                bestLength = Math.max(bestLength, end - start + 1);
            }
        }
        return bestLength;
    }
}
