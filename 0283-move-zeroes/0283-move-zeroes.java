class Solution {
    public void moveZeroes(int[] nums) {
        int slow = 0;
        int fast = 0;
        for(fast = 0;fast < nums.length;fast++){
            if(nums[slow] == 0 && nums[fast] == 0){
                continue;
            }
            if(nums[slow] == 0 && nums[fast] != 0){
                int temp = nums[slow];
                nums[slow] = nums[fast];
                nums[fast] = temp;
                slow++;
            }
            if(nums[slow] != 0 && nums[fast] != 0){
                slow++;
            }
        }
    }
}