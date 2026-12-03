class Solution {
    public int[] twoSum(int[] nums, int target) {
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]+nums[j]==target){
                    return new int[] {i,j};
                }
            }
        }
        return nums;
    }
}

public class Two_sum {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // Test case 1: Valid solution exists
        int[] nums1 = {2, 7, 11, 15};
        int target1 = 9;
        int[] result1 = solution.twoSum(nums1, target1);
        System.out.println("Output: [" + result1[0] + "," + result1[1] + "]");

        // Test case 2: No valid solution (unexpected input)
        int[] nums2 = {1, 2, 3};
        int target2 = 10;
        int[] result2 = solution.twoSum(nums2, target2);
        if (result2 == nums2) {
            System.out.println("Fallback return: Original array returned.");
        } else {
            System.out.println("Output: [" + result2[0] + "," + result2[1] + "]");
        }
    }
}
