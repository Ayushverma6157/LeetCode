class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] suff=new int[nums.length];
        suff[suff.length-1]=1;
        for(int i=nums.length-2;i>=0;i--) suff[i]=suff[i+1]*nums[i+1];
        int product=nums[0];
        for(int i=1;i<nums.length;i++){
            suff[i]=suff[i]*product;
            product=product*nums[i];
        }
        return suff;

    }
}