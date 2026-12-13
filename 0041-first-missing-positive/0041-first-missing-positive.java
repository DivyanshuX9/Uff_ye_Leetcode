class Solution {
    public int firstMissingPositive(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            while(nums[i]>0 && nums[i]<=n && nums[nums[i]-1]!=nums[i]){
                int cor=nums[i]-1;

                int temp=nums[i];
                nums[i]=nums[cor];
                nums[cor]=temp;
            }      
        }

        for(int a=0;a<n;a++){
            if(nums[a]!=a+1){
                return a+1;
            }
        }
        return n+1;
    }
}