class Solution {
    public int removeDuplicates(int[] nums) {
        int count=0;
        if(nums.length==0){
            return 0;
        }
        count=1;
        int check=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]==nums[i-1]){
                check++;
                count++;
                if(check>2){
                    check--;
                    count--;
                    nums[i-1]=Integer.MAX_VALUE;
                }
            }else{
                count++;
                check=1;
            }
        }
        Arrays.sort(nums);
        return count;
    }
}