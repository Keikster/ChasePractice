import java.util.Arrays;

public class RemoveDuplicates {

// Given an integer array nums sorted in non-decreasing order, remove the duplicates in-place such that each unique element appears only once. The relative order of the elements should be kept the same.
    public static int removeDuplicates(int[] nums) {
        if (nums == null) return 0;

        int i = 0;

        for(int j = 1; j < nums.length; j++) {
            if(nums[j] != nums[i]) {
                i++;
                nums[i] = nums[j];
            }
        }
        return i + 1;
    }

    public static void main(String[] args) {
        int[] nums1 = {1,1,2,3,3,4,5};

        int k = removeDuplicates(nums1);

        System.out.println("There are " + k + " unique numbers");
        System.out.println("The new array is: ");
        System.out.println(Arrays.toString(Arrays.copyOf(nums1, k)));
    }



}

//import java.util.Arrays;
//
//public class RemoveDuplicates {
//
//    // i is slow pointer, j is fast pointer
//    public static int removeDuplicates (int[] nums) {
//        if (nums.length == 0) return 0;
//
//        int i = 0;
//
//        for (int j = 1; j < nums.length; j++) {
//            if (nums[j] != nums[i]) {
//                i++;
//                nums[i] = nums[j];
//            }
//        }
//
//        return i + 1;
//    }
//
//    public static void main(String[] args) {
//        int[] nums = {0,0,1,1,1,2,2,3,3,4};
//
//        int k = removeDuplicates(nums);
//
//        System.out.println("Number of unique elements: " + k);
//        System.out.println("Array after removing duplicates: ");
//        System.out.println(Arrays.toString(Arrays.copyOf(nums, k)));
//
//    }
//}
