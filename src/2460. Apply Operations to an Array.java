class Solution {
    public int[] applyOperations(int[] nums) {

        for(int i = 0; i < nums.length - 1; i++){
            if(nums[i] == nums[i + 1]){
                nums[i] = nums[i] * 2;
                nums[i+1] = 0;
            }
        }

        int l = 0;
        for(int r = 0; r < nums.length; r++){
            if(nums[r] != 0 ){
                nums[l] = nums[r];
                l++;
            }
        }

        while(l < nums.length){
            nums[l] = 0;
            l++;
        }

        return nums;


    }
}