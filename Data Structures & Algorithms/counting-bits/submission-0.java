class Solution {
    public int[] countBits(int n) {
        int[] res = new int[n + 1];
        for(int i = 0; i <= n; i++){
            int numberOf1bits = 0;
            for(int j = 0; j <= 31; j++){
                int mask = 1 << j;
                numberOf1bits += (i & mask) == 0 ? 0 : 1;
            }
            res[i] = numberOf1bits;
        }
        return res;
    }
}
