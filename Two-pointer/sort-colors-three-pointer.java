// Using bubble sort technique (brute-force)
class Solution {
    public int[] sortColors(int[] nums) {
    
        for(int i = 0;i<nums.length-1;i++){
        int flag =0 ; 
        for(int j = 0;j<nums.length-1-i;j++) {
            if(nums[j]>nums[j+1]){
            nums[j] = nums[j]^nums[j+1];
            nums[j+1] = nums[j]^nums[j+1];
            nums[j]=nums[j]^nums[j+1];
       
            flag = 1;
            }
            
        }
        if(flag==0){
            return nums;
        }
    }
    return nums;
    }
}

// Optimum Approach - Dutch National Flag Alogrithm
// This solution uses the Dutch National Flag algorithm to sort the colors in one pass. We maintain three pointers: low, mid, and high. 'low' tracks the position for the next 0, 'mid' is the current element being inspected, and 'high' tracks the position for the next 2. As we scan the array, we swap elements to push 0s to the beginning and 2s to the end. This guarantees that all 0s come first, then 1s, and finally 2s.

// The Dutch National Flag (DNF) algorithm, proposed by Edsger Dijkstra, efficiently sorts an array of three distinct values (typically 0s, 1s, and 2s) in O(n) time and O(1) space. It uses three pointers—low (0s), mid (1s), and high (2s)—to partition the array in a single pass, moving 0s to the front, 2s to the back, and keeping 1s in the middle. 

class Solution {
    public int[] sortColors(int[] nums) {
        int low=0,mid=0,high=nums.length-1;
        while(mid<=high){
            if(nums[mid]==0){
                nums[low] = nums[low]^nums[mid];
                nums[mid] = nums[low]^nums[mid];
                nums[low] = nums[low]^nums[mid];
                low++;
                mid++;
            }
            else if(nums[mid]==2){
                nums[high] = nums[high]^nums[mid];
                nums[mid] = nums[high]^nums[mid];
                nums[high] = nums[high]^nums[mid];
                high--;
            }
            else{
                mid++;
            }
        }
        return nums;
    }
    }






















