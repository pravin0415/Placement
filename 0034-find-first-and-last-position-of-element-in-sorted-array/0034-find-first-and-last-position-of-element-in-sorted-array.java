class Solution {
    public int[] searchRange(int[] nums, int target) {
        int lo=0;
        int hi=nums.length-1;
        int start=-1;
        int end=-1;

        while(lo<=hi){
            int mid=lo+(hi-lo)/2;

            if(nums[mid] > target){
                //go left
                hi=mid-1;
            }
            else if(nums[mid] < target){
                //go right
                lo=mid+1;
            }
            else{
                start=mid;
                hi=mid-1;
            }
        }
        lo=0;
        hi=nums.length-1;
        while(lo<=hi){
            int mid=lo+(hi-lo)/2;

            if(nums[mid] > target){
                //go left
                hi=mid-1;
            }
            else if(nums[mid] < target){
                //go right
                lo=mid+1;
            }
            else{
                end=mid;
                lo=mid+1;
            }
        }
        return new int[]{start,end};
    }
}