class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            if(tokens[i].equals("+") || tokens[i].equals("-") || tokens[i].equals("/") || tokens[i].equals("*")){
                int a=st.pop();
                int b=st.pop();
                if(tokens[i].equals("+")){
                    int c=a+b;
                    st.push(c);
                }else if(tokens[i].equals("-")){
                    int c=b-a;
                    st.push(c);
                }else if(tokens[i].equals("*")){
                    int c=a*b;
                    st.push(c);
                }else{
                    int c=b/a;
                    st.push(c);
                }
            }else{
                st.push(Integer.parseInt(tokens[i]));
            }
        }
        return st.pop();
    }
}