class Solution {
    static StringBuilder sb;
    public void count(int n){
        if(n==1){
            sb.append(Integer.toString(n));
            System.out.println("at n = "+n+" sb is ="+sb);
            return;
        }
        count(n-1);
        int count=1;
        StringBuilder r=new StringBuilder();
        for(int i=0;i<sb.length();i++){
            if(i==sb.length()-1){
                r.append(count);
                r.append(sb.charAt(i));
            }else if(sb.charAt(i)==sb.charAt(i+1)){
                count++;
            }else{
                r.append(count);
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

// class Solution {
//     static StringBuilder sb;

//     public void count(int n) {
//         if(n == 1) {
//             sb.append("1");
//             return;
//         }

//         count(n-1);

//         int count = 1;
//         StringBuilder r = new StringBuilder();

//         for(int i = 0; i < sb.length(); i++) {
//             if(i == sb.length()-1) {
//                 r.append(count);
//                 r.append(sb.charAt(i));
//             }
//             else if(sb.charAt(i) == sb.charAt(i+1)) {
//                 count++;
//             }
//             else {
//                 r.append(count);
//                 r.append(sb.charAt(i));
//                 count = 1;
//             }
//         }

//         sb = r;
//     }

//     public String countAndSay(int n) {
//         sb = new StringBuilder();
//         count(n);
//         return sb.toString();
//     }
// }
