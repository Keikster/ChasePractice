import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
//    Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            int need = target - nums[i];

            if(seen.containsKey(need)) {
                return  new int[] {seen.get(need), i};
            }
            seen.put(nums[i], i);
        }
        return new int[] {-1, -1};

    }
}
//public class TwoSum {
//
//    // Use a HashMap to get need (target - i)
//    public static int[] twoSum(int[] nums, int target) {
//        Map<Integer, Integer> seen = new HashMap<>();
//
//        for (int i = 0; i < nums.length; i++) {
//            int need = target - nums[i];
//
//            if(seen.containsKey(need)) {
//                return new int[] {seen.get(need), i};
//            }
//            seen.put(nums[i], i );
//        }
//        return new int[]{-1, -1};
//    }
//
//    public static void main(String[] args) {
//        int[] nums1 = {1, 3, 6, 7, 3};
//
//        System.out.println(Arrays.toString(twoSum(nums1, 9)));
//    }
//
//}
