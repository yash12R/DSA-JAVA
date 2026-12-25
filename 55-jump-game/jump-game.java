class Solution {
    public boolean canJump(int[] nums) {
        
        int maxind=0;
        int n=nums.length;

        for(int i=0;i<n;i++){

        // Check whether current index is reachable
        if(i>maxind)
        return false;

        // Update the maximum reachable index
        maxind= Math.max(maxind,i+nums[i]);
        }
        return true;

    }

    //Time Complexity: O(N)
    //Space Complexity: O(1)
}