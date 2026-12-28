class Solution {
    public int removeDuplicates(int[] nums) {
        int count = 1;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i] != nums[i+1]){
                count++;
            }
        }
        int i=0;
        int j=1;
        for(j=1;j<nums.length;j++){
            if(nums[i] == nums[j]){
                continue;
            }
            if(nums[i] != nums[j]){
                nums[i+1] = nums[j];
                i++;
            }
        }
        return count;
    }
}