class Solution {
    public String smallestEquivalentString(String s1, String s2, String baseStr) {
        HashSet<HashSet<Character>> set=new HashSet<>();
        HashSet<Character> check=new HashSet<>();
        for(int i=0;i<s1.length();i++){
            if(!check.contains(s1.charAt(i)) && !check.contains(s2.charAt(i))){
                HashSet<Character> s=new HashSet<>();
                s.add(s1.charAt(i));
                s.add(s2.charAt(i));
                check.add(s1.charAt(i));
                check.add(s2.charAt(i));
                set.add(s);
            }else if(check.contains(s1.charAt(i)) && check.contains(s2.charAt(i))){
                HashSet<Character> zz=null;
                for(HashSet<Character> x:set){
                    if(x.contains(s1.charAt(i))){
                        for(HashSet<Character> xx:set){
                            if(xx.contains(s2.charAt(i))){
                                if(x!=xx){
                                for(char z:xx){
                                    x.add(z);
                                }
                                    zz=xx;
                                }
                                break;
                            }
                        }
                        break;
                    }
                }
                set.remove(zz);
            }
            else if(check.contains(s1.charAt(i))){
                for(HashSet<Character> x:set){
                    if(x.contains(s1.charAt(i))){
                        x.add(s2.charAt(i));
                        check.add(s2.charAt(i));
                        break;
                    }
                }
            }else{
                for(HashSet<Character> x:set){
                    if(x.contains(s2.charAt(i))){
                        x.add(s1.charAt(i));
                        check.add(s1.charAt(i));
                        break;
                    }
                }
            }
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<baseStr.length();i++){
            char x=baseStr.charAt(i);
            for(HashSet<Character> y:set){
                if(y.contains(x)){
                    for(char z:y){
                        if((x-'0')>(z-'0')){
                            x=z;
                        }
                    }
                }
            }
            sb.append(x);
        }
        return sb.toString();
    }
}