class Solution {
    public int compareVersion(String version1, String version2) {
        StringBuilder s1=new StringBuilder();
        StringBuilder s2=new StringBuilder();
        int n1=0;int n2=0;
        while(n1 < version1.length() || n2<version2.length()){
            while(n1 < version1.length() && version1.charAt(n1)!='.'){
                if(version1.charAt(n1)=='0' && s1.length()==0){
                    n1++;
                    continue;
                }else{
                    s1.append(version1.charAt(n1));
                    n1++;
                }
            }
            while(n2 < version2.length() && version2.charAt(n2)!='.'){
                if(version2.charAt(n2)=='0' && s2.length()==0){
                    n2++;
                    continue;
                }else{
                    s2.append(version2.charAt(n2));
                    n2++;
                }
            }
            int a=0;
            int b=0;
            if(s1.length()>0){
                a=Integer.parseInt(s1.toString());
            }
            if(s2.length()>0){
                b=Integer.parseInt(s2.toString());
            }
            if(a<b){
                return -1;
            }else if(a>b){
                return 1;
            }else{
                n1++;n2++;
            }
            s1=new StringBuilder();
            s2=new StringBuilder();
        }
        return 0;
    }
}