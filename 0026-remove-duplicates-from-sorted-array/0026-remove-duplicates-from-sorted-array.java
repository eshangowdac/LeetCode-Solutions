class Solution {
    public int removeDuplicates(int[] nums) {
        int x = 0;
        // int y=0;
        for(int i =1;i<nums.length;i++){
            if(nums[x]!=nums[i]){
                x++;
            
                nums[x] = nums[i];
            }
        }
        return x+1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna