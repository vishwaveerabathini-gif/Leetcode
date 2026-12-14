class Solution {
    public List<String> partitionString(String s) {
        ArrayList<String> a=new ArrayList<>();
        HashSet<String> set=new HashSet<>();
        int end=0;
        StringBuilder sb=new StringBuilder();
        while(end<s.length()){
            int i=1;
            sb.append(s.charAt(end));
            String r=sb.toString();
            if(!set.contains(r)){
                a.add(r);
                set.add(r);
                sb=new StringBuilder();
                end+=i;
            }else{
                while((end+i)<s.length()){
                    sb.append(s.charAt(end+i));
                    String l=sb.toString();
                    if(!set.contains(l)){
                        set.add(l);
                        a.add(l);
                        break;
                    }else{
                        i++;
                    }
                }
                sb=new StringBuilder();
                end+=(i+1);
            }
        }
        return a;
    }
}