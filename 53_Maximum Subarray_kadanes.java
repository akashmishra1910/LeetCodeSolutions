//53. Maximum Subarray

//Given an integer array nums, find the subarray with the largest sum, and return its sum.
class Solution {
    public int maxSubArray(int[] nums) {
        int n=nums.length;
        int maxi=Integer.MIN_VALUE;
        int sum=0;
        int start=0;
        int ansStart=-1;
        int ansEnd=-1;
        for(int i=0;i<n;i++)
        {
            sum+=nums[i];
            if(sum==0) {
                start=i;
            }
            if(sum>maxi){
                maxi=sum;
                ansStart=start;
                ansEnd=i;
            }
            if(sum<0){
                sum=0;
            }
        }
        return maxi;
        
    }
}

