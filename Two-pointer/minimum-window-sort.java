// Logic-> The code works by first identifying the unsorted segment of the array. It then determines the minimum and maximum within that segment and extends the window if necessary
class Solution {
    public int minimumWindowSort(int[] nums) {
        int l = nums.length;
        int left =0,right = l-1;

        while(left<l-1 && nums[left]<=nums[left+1]){
            left++;
        }
        if(left==l-1) return 0;

        while(right>0 && nums[right]>=nums[right-1]){
           right--;
        }

        int subMin = Integer.MAX_VALUE;
        int subMax = Integer.MIN_VALUE;

        for(int i=left;i<=right;i++){
            subMax = subMax>nums[i] ? subMax : nums[i];
            subMin = subMin<nums[i] ? subMin : nums[i];
        }

        while(left>=0 && nums[left]>subMin){
            left--;
        }

        while(right<=l-1 && nums[right]<subMax){
            right++;
        }

        return right-left-1;
    }
}