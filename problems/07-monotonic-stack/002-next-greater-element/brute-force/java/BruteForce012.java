import java.util.*;

class BruteForce012 {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] answer = new int[nums1.length];

        for (int query = 0; query < nums1.length; query++) {
            int position = -1;
            for (int index = 0; index < nums2.length; index++) {
                if (nums2[index] == nums1[query]) {
                    position = index;
                    break;
                }
            }

            answer[query] = -1;
            for (int index = position + 1; index < nums2.length; index++) {
                if (nums2[index] > nums1[query]) {
                    answer[query] = nums2[index];
                    break;
                }
            }
        }
        return answer;
    }
}
