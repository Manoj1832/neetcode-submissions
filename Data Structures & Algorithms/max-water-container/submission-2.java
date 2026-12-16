class Solution {
    public int maxArea(int[] h) {
        int l = 0, r = h.length -1,max = 0;
        while(l < r){
            int minH = Math.min(h[l],h[r]);
            int area = minH * (r-l);
            if(area > max) max = area;
            if(h[l] < h[r]) l++;
            else r--;
        }
        return max;
    }
}
