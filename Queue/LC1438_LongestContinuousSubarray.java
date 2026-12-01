class Solution {
    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> maxDeq= new ArrayDeque<>();
        Deque<Integer> minDeq= new ArrayDeque<>();
        int left =0;
        int maxLen =0;
        for(int right=0;right<nums.length;right++){

            while(!maxDeq.isEmpty() && nums[maxDeq.peekLast()]<nums[right]){
                maxDeq.pollLast();
            }
            maxDeq.offerLast(right);

            while(!minDeq.isEmpty() && nums[minDeq.peekLast()]>nums[right]){
                minDeq.pollLast();
            }
            minDeq.offerLast(right);

            while(nums[maxDeq.peekFirst()]-nums[minDeq.peekFirst()]>limit){
                if(maxDeq.peekFirst()==left){
                    maxDeq.pollFirst();
                }
                if(minDeq.peekFirst()==left){
                    minDeq.pollFirst();
                }
                left++;
                
            }
            maxLen = Math.max(maxLen,right-left+1);
        }
        return maxLen;
        
    }
}
