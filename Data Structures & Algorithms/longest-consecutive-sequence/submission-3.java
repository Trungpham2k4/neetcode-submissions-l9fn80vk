class Solution {
    public int longestConsecutive(int[] nums) {
        TreeMap<Integer, Integer> map = new TreeMap<>();
        int res = 0;
        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int length = 1;
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(map.containsKey(entry.getKey() + 1)){
                length++;
            }else{
                length = 1;
            }
            res = Math.max(res,length);
        }
        return res;
    }
}
