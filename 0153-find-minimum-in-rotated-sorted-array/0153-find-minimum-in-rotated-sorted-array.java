class Solution {
    public int findMin(int[] nums) {
        int st=0;
        int en=nums.length-1;
        int min=Integer.MAX_VALUE;
        while(st<=en){
            int mid=st+(en-st)/2;
            if(nums[mid]>=nums[st]){
                min=Math.min(min,nums[st]);
                st=mid+1;
            }
            else{
                min=Math.min(min,nums[mid]);
                en=mid-1;
            }
        }
        return min;
    }
}