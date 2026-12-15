class Solution {
    public void swap(int[] nums,int a,int b){
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }
    public void sortColors(int[] nums) {
        if(nums.length==1) return ;
        int z=0;
        int o=0;
        int t=0;
        for(int x:nums){
            if(x==0) z++;
            else if(x==1) o++;
            else t++;
        }
        int ptr1=0;
        int ptr2=z;
        int ptr3=z+o;
        int itr=0;
        while(itr<nums.length){
            if(nums[itr]==2 && t>0){swap(nums,ptr3,itr); ptr3++;t--;}
            else if(nums[itr]==1 && o>0){swap(nums,ptr2,itr); ptr2++;o--;}
            else itr++;
        }
        return ;
    }
}