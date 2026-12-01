class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] ans = new int[nums.length-k+1];
        Deque<Integer> maxDeq = new ArrayDeque<>();
        for(int right=0;right<k;right++){
            while(!maxDeq.isEmpty() && nums[maxDeq.peekLast()]<nums[right]){
                maxDeq.pollLast();
            }
            maxDeq.offerLast(right);
        }
        ans[0]= nums[maxDeq.peekFirst()]; 
        for(int right =k;right<nums.length;right++){
            if(nums[right-k]==nums[maxDeq.peekFirst()]){// more suitable //right-k==maxDeq.peekFirst() 
                maxDeq.pollFirst();
            }
            while(!maxDeq.isEmpty() && nums[maxDeq.peekLast()]<nums[right]){
                maxDeq.pollLast();
            }
            maxDeq.offerLast(right);
            ans[right-k+1]= nums[maxDeq.peekFirst()]; 
        }
        return ans;
    }
}
