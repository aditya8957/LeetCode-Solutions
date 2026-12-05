class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();

        int n = s.length();
        for(int i=0; i<n; i++){
            if(st.isEmpty() || (Math.abs(st.peek()-s.charAt(i)) != 1 && Math.abs(st.peek()-s.charAt(i)) != 25)){
                st.push(s.charAt(i));
            }
            else{
                if(!st.isEmpty() && (Math.abs(st.peek()-s.charAt(i)) == 1 || Math.abs(st.peek()-s.charAt(i)) == 25) ){
                    st.pop();
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}