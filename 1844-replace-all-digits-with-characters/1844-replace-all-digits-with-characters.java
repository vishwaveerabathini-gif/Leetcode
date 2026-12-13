class Solution {
    public char shift(char x,int c){
        int a=(int)x;
        int b=a+c;
        return (char)b;
    }
    public String replaceDigits(String s) {
        if(s.length()==1){
            return s;
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length()-1;i+=2){
            int c=s.charAt(i+1)-'0';
            sb.append(s.charAt(i));
            sb.append(shift(s.charAt(i),c));
        }
        if(s.length()%2!=0){
            sb.append(s.charAt(s.length()-1));
        }
        return sb.toString();
    }
}