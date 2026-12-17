class Solution {
    static StringBuilder sb;
    public void count(int n){
        if(n==1){
            sb.append(Integer.toString(n));
            return;
        }
        count(n-1);
        int count=1;
        StringBuilder r=new StringBuilder();
        for(int i=0;i<sb.length();i++){
            if(i==sb.length()-1){
                r.append(Integer.toString(count));
                r.append(sb.charAt(i));
            }else if(sb.charAt(i)==sb.charAt(i+1)){
                count++;
            }else{
                r.append(Integer.toString(count));
                r.append(sb.charAt(i));
                count=1;
            }
        }
        sb=r;
    }
    public String countAndSay(int n) {
        sb=new StringBuilder();
        count(n);
        return sb.toString();
    }
}