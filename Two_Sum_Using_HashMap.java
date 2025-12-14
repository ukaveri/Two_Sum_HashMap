import java.util.HashMap;
import java.util.Map;

class Solution {

    public int[] twoSum(int[] nums, int target) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int needed = target - nums[i];

            if (map.containsKey(needed)) {
                return new int[]{ map.get(needed), i };
            }

            map.put(nums[i], i);
        }

        return new int[]{ -1, -1 };
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Solution obj = new Solution();

        int[] nums = {3, 2, 4};
        int target = 6;

        int[] result = obj.twoSum(nums, target);

        System.out.println("Index 1: " + result[0]);
        System.out.println("Index 2: " + result[1]);
    }
}
