class Solution {
    public int singleNumber(int[] nums) {
        int left=0;
        int freq=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            if(map.containsKey(num)) map.put(num,map.getOrDefault(num,0)+1);
            else map.put(num,1);
        }
        for(var entry: map.entrySet()){
            if(entry.getValue()!=3) return entry.getKey();
        }
        return 0;
    }
}