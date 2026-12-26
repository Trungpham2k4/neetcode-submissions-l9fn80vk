class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] lcs = new int[text1.length()][text2.length()];
        boolean exist = false;
        for(int i = 0; i < text1.length(); i++){
            for(int j = 0; j < text2.length(); j++){
                if (text1.charAt(i) == text2.charAt(j)){
                    if (i == 0 || j == 0){
                        lcs[i][j] = 1;
                    }else{
                        lcs[i][j] = lcs[i-1][j-1] + 1;
                    }
                }else{
                    if (i == 0 && j == 0){
                        continue;
                    }else if (i == 0){
                        lcs[i][j] = lcs[i][j-1];
                    }else if (j == 0){
                        lcs[i][j] = lcs[i-1][j];
                    }else{
                        lcs[i][j] = Math.max(lcs[i-1][j], lcs[i][j-1]);
                    }
                }
            }
        }
        return lcs[text1.length()-1][text2.length() -1];
    }
}
