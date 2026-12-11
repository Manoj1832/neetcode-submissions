class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int res[] = new int[nums.length - k + 1];

        Deque<Integer> q = new ArrayDeque<>();

        int l = 0, r = 0, idx = 0;

        while(r < nums.length){

            while(!q.isEmpty() && nums[q.peekLast()] < nums[r]){
                q.pollLast();
            }
            q.offerLast(r);

            if(l > q.peekFirst()){
                q.pollFirst();
            }

            if( r + 1 >= k){
                res[idx++] = nums[q.peekFirst()];
                l++;
            }
            r++;
        }

        return res;
    }
}
