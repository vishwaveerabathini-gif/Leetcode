class Solution {
    public String findCommonResponse(List<List<String>> responses) {
        if(responses.size()==0){
            return "";
        }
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
        int m=0;
        ArrayList<String> arr=new ArrayList<>();
        for(int x:map.values()){
            m=Math.max(m,x);
        }
        System.out.print(m);
        for(String x:map.keySet()){
            if(map.get(x)==m){
                arr.add(x);
            }
        }
        Collections.sort(arr);
        return arr.get(0);
    }
}