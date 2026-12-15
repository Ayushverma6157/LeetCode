class Solution {
    public int[] merger(int[] left, int[] right){
        int[] merged=new int[left.length+right.length];
        int lp=0;
        int rp=0;
        int itr=0;
        while(lp<left.length && rp<right.length){
            if(left[lp]<right[rp]) merged[itr++]=left[lp++];
            else merged[itr++]=right[rp++];
        }
        while(lp<left.length){
            merged[itr++]=left[lp++];
        }
        while(rp<right.length){
            merged[itr++]=right[rp++];
        }
        return merged;
    }
    public int[] ms(int[]nums,int l,int r){
        if(l==r) return new int[]{nums[l]};
        int mid=(l+r)/2;
        int[] left=ms(nums,l,mid);
        int[] right=ms(nums,mid+1,r);
        return merger(left,right);
    }
    public int[] sortArray(int[] nums) {
        return ms(nums,0,nums.length-1);
    }
}