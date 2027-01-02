class Solution {
    public int secondHighest(String s) {
        char[] c=s.toCharArray();
        
        HashSet<Integer> a=new HashSet<>();
        for(char r: c){
            if(Character.isDigit(r)){
                a.add(r-'0');
            }
        }
        
TreeSet<Integer> descending = new TreeSet<>(Comparator.reverseOrder());

    descending.addAll(a);
     if (descending.size() < 2) {
            return -1;
        }
        
        descending.pollFirst();
        return descending.first();
        
    }
}