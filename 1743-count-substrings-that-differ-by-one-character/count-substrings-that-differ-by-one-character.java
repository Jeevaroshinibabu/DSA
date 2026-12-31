class Solution {
    public int countSubstrings(String s, String t) {
        int r=0;
        for(int i=0;i<s.length();i++){
            for(int j=0;j<t.length();j++){
                int d=0;
                for(int k=0;i+k<s.length()&&j+k<t.length();k++){
                    if(s.charAt(i+k)!=t.charAt(j+k)){
                        d++;
                    }
                    if(d==1){
                        r++;
                    }
                    if(d>1){
                        break;
                    }
                }
            }
        }
        return r;
    }
}