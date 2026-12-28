class Solution {
    public int removeDuplicates(int[] nums) {
       LinkedHashSet<Integer> hs = new LinkedHashSet<>();
        for(int i=0;i<nums.length;i++){
                hs.add(nums[i]);
        }
        
        int k=0;
        for(int val: hs){
            nums[k]=val;
            k++;
        }
        return k;
    }
}