class Solution {
    public boolean isAnagram(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }

        int[] frequency = new int[26];

        for (int index = 0; index < first.length(); index++) {
            frequency[first.charAt(index) - 'a']++;
            frequency[second.charAt(index) - 'a']--;
        }

        for (int count : frequency) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }
}
