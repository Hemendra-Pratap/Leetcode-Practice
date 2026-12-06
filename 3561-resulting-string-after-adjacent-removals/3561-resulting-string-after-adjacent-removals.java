class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        int idx = 0;
        while(idx < s.length()){
            if(!st.isEmpty()){
                int diff  = Math.abs(st.peek() - s.charAt(idx));
                if(diff == 1 || diff == 25){
                    st.pop();
                }else{
                    st.push(s.charAt(idx));
                }
            }else{
                st.push(s.charAt(idx));
            }
            idx++;
        }

        StringBuilder sb = new StringBuilder();

        for(char ch : st){
            sb.append(ch);
        }
        return sb.toString();
    }
}