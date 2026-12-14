class Solution {
    public int minEatingSpeed(int[] nums, int h) {
        int low = 1;
        int high = 0;
        
 
        for (int i = 0; i < nums.length; i++) {
            high = Math.max(high, nums[i]);
        }
        
        int ans = high;
        
     
        while (low <= high) {
            int mid = low + (high - low) / 2;
            
            if (canFinish(nums, mid, h)) {
                ans = mid;         
                high = mid - 1;
            } else {
                low = mid + 1;     
            }
        }
        
        return ans;
    }
    
    private boolean canFinish(int[] nums, int k, int h) {
        long totalHours = 0;
        for (int i = 0; i < nums.length; i++) {
            totalHours += (nums[i] + k - 1) / k;
        }
        return totalHours <= h;
    }
}