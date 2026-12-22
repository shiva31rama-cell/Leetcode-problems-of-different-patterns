import java.util.*;

class BruteForce003 {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> uniqueTriplets = new HashSet<>();

        for (int first = 0; first < nums.length; first++) {
            for (int second = first + 1; second < nums.length; second++) {
                for (int third = second + 1; third < nums.length; third++) {
                    if (nums[first] + nums[second] + nums[third] == 0) {
                        List<Integer> triplet = new ArrayList<>(Arrays.asList(
                            nums[first], nums[second], nums[third]
                        ));
                        Collections.sort(triplet);
                        uniqueTriplets.add(triplet);
                    }
                }
            }
        }
        return new ArrayList<>(uniqueTriplets);
    }
}
