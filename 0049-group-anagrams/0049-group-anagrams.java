class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,ArrayList<String>> map=new HashMap<>();
        for(int i=0;i<strs.length;i++){
            char[] a=strs[i].toCharArray();
            Arrays.sort(a);
            String str=new String(a);
            if(map.containsKey(str)){
                map.get(str).add(strs[i]);
            }else{
                ArrayList<String> abc=new ArrayList<>();
                abc.add(strs[i]);
                map.put(str,abc);
            }
        }
        List<List<String>> arr=new ArrayList<>();
        for(List<String> x:map.values()){
            arr.add(x);
        }
        return arr;
    }
}