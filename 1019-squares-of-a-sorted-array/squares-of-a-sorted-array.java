class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int result[] = new int[n];
        int left = 0;
        int right = n - 1;
        int k = n - 1;
        while (left <= right) {
            if (nums[left] * nums[left] > nums[right] * nums[right]) {
                result[k] = nums[left] * nums[left];
                left++;
                }else{
                    result[k] = nums[right] * nums[right];
                    right--;
            }
            k--;
        }
        return result;
    }
}
