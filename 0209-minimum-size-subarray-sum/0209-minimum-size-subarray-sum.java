class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int min=Integer.MAX_VALUE;
        int curr=0;
        int st=0;
        int en=0;
        while(en<nums.length){
            if(curr>=target){
                min=Math.min(min,(en-st));
                while(curr>=target){
                    min=Math.min(min,(en-st));
                    // System.out.println("curr is "+curr+"at st "+st+" en is "+en);
                    curr-=nums[st];
                    st++;
                    // System.out.println("curr is "+curr+"at st "+st+" en is "+en+" min "+(en-st));
                }
                curr+=nums[en];
            }else{
                curr+=nums[en];
            }
            en++;
        }
        while(curr>=target){
            min=Math.min(min,(en-st));
            // System.out.println("curr is "+curr+"at st "+st+" en is "+en);
            curr-=nums[st];
            st++;
            // System.out.println("curr is "+curr+"at st "+st+" en is "+en+" min "+(en-st));
        }
        if(min==Integer.MAX_VALUE){
            return 0;
        }
        return min;
    }
}