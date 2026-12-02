class Solution {
    public int subarraySum(int[] nums, int k) {
        int prefix=0,count=0;
        HashMap <Integer,Integer> map= new HashMap <>();
        map.put(0,1);
        for(int n :nums){
            prefix+=n;
            if(map.containsKey(prefix-k)){
                count+=map.get(prefix-k);
            }
        map.put(prefix,map.getOrDefault(prefix,0)+1);
            
        }
        return count;  
    }
}