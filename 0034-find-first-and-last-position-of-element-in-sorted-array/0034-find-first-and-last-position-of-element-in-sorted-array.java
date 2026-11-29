class Solution {
    public int[] searchRange(int[] nums, int target) {
        int low=0;
        int high=nums.length-1;
        int ar[]={-1,-1};
         while(low <= high){
            int mid = low + (high - low) / 2;

            if(nums[mid] >= target){
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }

        if(low==nums.length || nums[low]!=target){return ar;}

        ar[0]=low;

        low=0;
        high=nums.length-1;

        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]<=target){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        ar[1]=high;
        return ar;
    }
}