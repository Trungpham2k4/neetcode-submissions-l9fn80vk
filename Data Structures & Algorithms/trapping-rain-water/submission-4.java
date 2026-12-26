class Solution {
    public int trap(int[] height) {
        // Intuition: Calculate based on width between 2 walls, not only height like 2 arrays solution
        Stack<Integer> st = new Stack<>(); // Min-Stack
        int res = 0;
        for(int i = 0; i < height.length; i++){
            while (!st.isEmpty() && height[i] >= height[st.peek()]){
                int idx = st.pop();
                if (!st.isEmpty()){
                    int h = Math.min(height[i], height[st.peek()]) - height[idx];
                    int width = i - 1 - st.peek();
                    res += h * width;
                }
            }
            st.push(i);
        }
        return res;
    }
}
