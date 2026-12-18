class Solution {
    public String findCommonResponse(List<List<String>> responses) {
        HashMap<String,Integer> map=new HashMap<>();
        for(int i=0;i<responses.size();i++){
            HashSet<String> set=new HashSet<>();
            for(int j=0;j<responses.get(i).size();j++){
                if(!set.contains(responses.get(i).get(j))){
                    set.add(responses.get(i).get(j));
                    if(!map.containsKey(responses.get(i).get(j))){
                        map.put(responses.get(i).get(j),1);
                    }else{
                        map.put(responses.get(i).get(j),map.get(responses.get(i).get(j))+1);
                    }
                }
            }
        }
        System.out.println(map);
        int m=0;
        String ans="";
        ArrayList<String> arr=new ArrayList<>();
        for(String x:map.keySet()){
            if(map.get(x)>m ||(map.get(x)==m && x.compareTo(ans)<0)){
                m=Math.max(m,map.get(x));
                ans=x;
            }
        }
        // System.out.print(m);
        // for(String x:map.keySet()){
        //     if(map.get(x)==m){
        //         arr.add(x);
        //     }
        // }
        // Collections.sort(arr);
        return ans;
    }
}