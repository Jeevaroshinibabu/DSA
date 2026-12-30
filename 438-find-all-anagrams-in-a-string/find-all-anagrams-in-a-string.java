class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> r=new ArrayList<>();
        int k=p.length();
        if(k>s.length()){
            return r;
        }

        int[] a1=new int[26];
        int[] a2=new int[26];

        for(int i=0;i<k;i++){
            a1[p.charAt(i)-'a']++;
            a2[s.charAt(i)-'a']++;
        }

        if(Arrays.equals(a1,a2)){
            r.add(0);
        }

        for(int i=k;i<s.length();i++){
            a2[s.charAt(i)-'a']++;
            a2[s.charAt(i-k)-'a']--;

            if(Arrays.equals(a1,a2)){
                r.add(i-k+1);
            }
        }

        return r;
        
    }
}