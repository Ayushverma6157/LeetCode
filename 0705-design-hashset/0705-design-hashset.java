class MyHashSet {
    int[] ans=new int[1000001];
    public MyHashSet() {
        
    }
    
    public void add(int key) {
        ans[key]=1;
    }
    
    public void remove(int key) {
        ans[key]=0;
    }
    
    public boolean contains(int key) {
        if(ans[key]==0) return false;
        return true;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */