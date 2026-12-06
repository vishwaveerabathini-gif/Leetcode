class Solution {
    // public String r1(StringBuilder s){
    //     if(s.length()==1){
    //         return s.toString();
    //     }
    //     for(int i=0;i<s.length()-1;i++){
    //         char a=s.charAt(i);
    //         char b=s.charAt(i+1);
    //         if((a=='z'&&b=='a')||(a=='a' &&b=='z')||(Math.abs(a-b)==1)){
    //             s.deleteCharAt(i);
    //             s.deleteCharAt(i);
    //             return r1(s);
    //         }
    //     }
    //     return s.toString();
    // }
    public String resultingString(String s) {
        // StringBuilder sb=new StringBuilder(s);
        // return r1(sb);
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            if(sb.length()>0){
                char b=sb.charAt(sb.length()-1);
                if(Math.abs(a-b)==1 ||(a=='a' && b=='z')||(a=='z'&& b=='a')){
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
            }
            sb.append(a);
        }
        while(sb.length()>1){
            char a=sb.charAt(0);
            char b=sb.charAt(sb.length()-1);
            if((a=='a' && b=='z')||(a=='z'&& b=='a')){
                sb.deleteCharAt(0);
                sb.deleteCharAt(sb.length()-1);
            }
            else{
                break;
            }
        }
        return sb.toString();
    }
}