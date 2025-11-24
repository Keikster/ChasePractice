public class MaxSubArray {

    /**
     * Given an integer array nums, find the contiguous subarray that has the
     * maximum possible sum and return the sum along with the start and end indices.
     *
     * Example:
     * Input:  [-2, 1, -3, 4, -1, 2, 1, -5, 4]
     * Output: Max Sum = 6, Start = 3, End = 6
     * Subarray = [4, -1, 2, 1]
     */
    public static int[] maxSubArray(int[] nums) {
        int currentSum = 0;
        int maxSum = 0;

        int start = 0;
        int end = 0;
        int tempStart = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[1] > currentSum + nums[i]) {
                currentSum = nums[i];
                tempStart = i;
            } else {
                currentSum += nums[i];
            }
        }
        return nums;
    }
}

//
//    public static int[] maxSubArray(int[] nums) {
//        int maxSum = nums[0];
//        int currentSum = nums[0];
//
//        int start = 0;
//        int end = 0;
//        int tempStart = 0;
//
//        for (int i = 1; i < nums.length; i++) {
//
//            // If starting fresh is better
//            if (nums[i] > currentSum + nums[i]) {
//                currentSum = nums[i];
//                tempStart = i;       // mark new start
//            } else {
//                currentSum += nums[i]; // continue sub array
//            }
//
//            // Update global max
//            if (currentSum > maxSum) {
//                maxSum = currentSum;
//                start = tempStart;   // lock in the real start
//                end = i;             // current index is the end
//            }
//        }
//
//        return new int[]{maxSum, start, end};
//    }
//   public static void main(String[] args) {
//        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
//
//        int[] result = maxSubArray(nums);
//
//        System.out.println("Max Sum: " + result[0]);
//        System.out.println("Start Index: " + result[1]);
//        System.out.println("End Index: " + result[2]);
//
//        // Optional: print the actual subarray
//        System.out.println("Subarray: " +
//                Arrays.toString(Arrays.copyOfRange(nums, result[1], result[2] + 1)));
//    }
//}
