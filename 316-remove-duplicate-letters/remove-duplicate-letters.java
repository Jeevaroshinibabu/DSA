class Solution {
    public String removeDuplicateLetters(String s) {
        int[] li=new int[26];
        for(int i=0;i<s.length();i++){
            li[s.charAt(i)-'a']=i;
        }
        boolean[] seen=new boolean[26];
        Stack<Character> st=new Stack<>();

        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            int idx=a-'a';

            if(seen[idx]){
                continue;
            }
            while(!st.isEmpty()&&st.peek()>a&&li[st.peek()-'a']>i){
                seen[st.pop()-'a']=false;
            }
            st.push(a);
            seen[idx]=true;

        }
        StringBuilder sb=new StringBuilder();
        for(char c:st){
            sb.append(c);
        }
        return sb.toString();
    }
}