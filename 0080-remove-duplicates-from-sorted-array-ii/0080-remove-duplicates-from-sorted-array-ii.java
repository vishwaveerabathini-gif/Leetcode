class Solution {
    public int removeDuplicates(int[] nums) {
        int count=1;
        int check=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]==nums[i-1]){
                check++;
                if(check>2){
                    check--;
                    nums[i-1]=Integer.MAX_VALUE;
                }else{
                    count++;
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