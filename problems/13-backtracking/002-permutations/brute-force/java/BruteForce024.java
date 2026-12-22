import java.util.*;

class BruteForce024 {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        build(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }

    private void build(int[] nums, boolean[] used,
                       List<Integer> current, List<List<Integer>> result) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int index = 0; index < nums.length; index++) {
            if (used[index]) continue;
            used[index] = true;
            current.add(nums[index]);
            build(nums, used, current, result);
            current.remove(current.size() - 1);
            used[index] = false;
        }
    }
}
