class Solution {
    public String intToRoman(int num) {
        HashMap<Integer,Character> map=new HashMap<>();
        map.put(1,'I');
        map.put(5,'V');
        map.put(10,'X');
        map.put(50,'L');
        map.put(100,'C');
        map.put(500,'D');
        map.put(1000,'M');
        int z=1;
        StringBuilder sb=new StringBuilder();
        while(num>0){
            int x=num%10;
            if(x<=3){
                for(int i=0;i<x;i++){
                    sb.insert(0,map.get(1*z));
                }
            }else if(x>3 && x<=8){
                if(x==4){
                    sb.insert(0,map.get(5*z));
                    sb.insert(0,map.get(1*z));
                }else if(x==5){
                    sb.insert(0,map.get(5*z));
                }else{
                    for(int i=0;i<(x-5);i++){
                        sb.insert(0,map.get(1*z));
                    }
                    sb.insert(0,map.get(5*z));
                }
            }else{
                sb.insert(0,map.get(10*z));
                sb.insert(0,map.get(1*z));
            }
            z*=10;
            num/=10;
        }
        return sb.toString();
    }
}