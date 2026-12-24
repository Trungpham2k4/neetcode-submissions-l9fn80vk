class Solution {
    public int reverseBits(int n) {
        List<Integer> bit1Pos = new ArrayList<>();
        for (int i = 0; i < 32; i++){
            int mask = 1 << i;
            if ((mask & n) != 0){
                bit1Pos.add(i);
            }
        }
        int res = 0;
        for (int num : bit1Pos){
            res |= 1 << (31 - num);
        }
        return res;
    }
}
