class Solution {
    public int minCost(int n) {
        int sum=0;
        while(n>1){
            sum+=(n-1);
            n--;
        }
        return sum;
    }
}