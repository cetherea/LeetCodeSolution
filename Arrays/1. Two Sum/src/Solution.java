import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

class Solution {
    public int[] twoSum(int[] nums, int target) {

        Map<Integer, List<Integer>> seen = IntStream.range(0, nums.length)
                .boxed()
                .collect(Collectors.groupingBy(
                        i -> nums[i]
                ));

        int[] ans = IntStream.range(0, nums.length)
                .filter(i -> seen.containsKey(target - nums[i]) &&
                        (seen.get(nums[i]).size() > 1 ||
                                nums[i] != target - nums[i]))
                .limit(2)
                .toArray();
        return ans;


    }
}