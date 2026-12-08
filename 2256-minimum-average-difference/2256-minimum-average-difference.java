class Solution {
    public int minimumAverageDifference(int[] nums) {
        long left=nums[0];
        long right=0;
        long pre=0;
        int ans=0;
        long diff=Long.MAX_VALUE;
        if(nums.length==1){
            return 0;
        }
        for(int i=1;i<nums.length;i++){
            right+=nums[i];
        }
        diff=(int)Math.abs(left-(right/(nums.length-1)));
        pre=diff;
        for(int i=1;i<nums.length;i++){
            left+=nums[i];
            right-=nums[i];
            if(i==(nums.length-1)){
                diff=left/nums.length;
            }
            else{
                diff=Math.abs((left/(i+1))-(right/(nums.length-i-1)));
            }
            if(pre>diff){
                pre=diff;
                ans=i;
            }
        }
        return ans;
    }
}