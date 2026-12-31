class Solution {
    public int maxArea(int[] height) {
        int lp=0;
        int rp=height.length-1;
        int maxArea=0;

        while(lp<rp){
            int ht = Math.min(height[rp], height[lp]);
            int width = rp-lp;
            int water = ht*width;
            maxArea = Math.max(maxArea, water);

            if(height[rp]>height[lp]){
                lp++;
            }else{
                rp--;
            }
        }
        return maxArea;
    }
}