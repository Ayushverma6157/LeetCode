class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] ans=new int[k];
        int itr=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++) map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        PriorityQueue<int[]> pq=new PriorityQueue<>(((a,b)->Integer.compare(a[0],b[0])));
        for(int x:map.keySet())
        {
            pq.offer(new int[]{map.get(x),x});
            if(pq.size()>k) pq.poll();
        }
    for(int i=0;i<k;i++) ans[i]=pq.poll()[1];
    return ans;
    }
}