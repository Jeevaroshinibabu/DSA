class Solution {
    public int trap(int[] height) {
        int lm=0,rm=0,w=0;
        int l=0,r=height.length-1;

        while(l<r){
            if(height[l]<=height[r]){
                lm=Math.max(lm,height[l]);
                w+=lm-height[l];
                l++;
            }else{
                rm=Math.max(rm,height[r]);
                w+=rm-height[r];
                r--;
            }
        }
        return w;
        
    }
}