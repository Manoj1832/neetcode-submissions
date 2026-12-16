class Solution {
    public int trap(int[] h) {
        int l = 0,r = h.length - 1,ans = 0,lmax=0,rmax=0;
        while(l < r){
            lmax = Math.max(lmax,h[l]);
            rmax = Math.max(rmax,h[r]);

            if(lmax <  rmax){
                ans+= lmax - h[l];
                l++;
            }
            else{
                ans+=  rmax - h[r];
                r--;
            }
        }
        return ans;
    }
}
