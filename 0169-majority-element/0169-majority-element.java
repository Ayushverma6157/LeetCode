class Solution {
    public int majorityElement(int[] nums) {
        if(nums.length==1) return nums[0];
        int ans=nums[0];
        int votes=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]!=ans) votes--;
            else votes++;
            if(votes==0){ans=nums[i];votes=1;}
        }
        return ans;
    }
}