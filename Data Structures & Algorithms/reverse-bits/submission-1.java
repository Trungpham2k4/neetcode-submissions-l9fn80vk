class Solution {
    public int reverseBits(int n) {
        int res = 0;
        for (int i = 0; i < 32; i++){
            int mask = 1 << i;
            if ((mask & n) != 0){
                res |= 1 << (31 - i);
            }
        }
        return res;
    }
}
