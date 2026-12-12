class MyHashMap {
    int[] ans=new int[1000001];
    boolean[] there=new boolean[1000001];
    public MyHashMap() {
        
    }
    
    public void put(int key, int value) {
        ans[key]=value;
        there[key]=true;
    }
    
    public int get(int key) {
        return there[key]?ans[key]:-1;
    }
    
    public void remove(int key) {
        ans[key]=0;
        there[key]=false;
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */