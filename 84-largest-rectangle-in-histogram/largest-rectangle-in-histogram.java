class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<Integer> st = new ArrayDeque<>();
        int n = heights.length;
        int MaxArea = 0;

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && heights[st.peek()] >= heights[i]) {
                int min = st.pop();
                int height = heights[min];
                int left = st.isEmpty() ? -1 : st.peek();
                int width = i - left - 1;
                int area = height * width;
                MaxArea = Math.max(MaxArea, area);
            }
            st.push(i);
        }

        while (!st.isEmpty()) {
            int min = st.pop();
            int height = heights[min];
            int left = st.isEmpty() ? -1 : st.peek();
            int width = n - left - 1;
            int area = height * width;
            MaxArea = Math.max(MaxArea, area);
        }

        return MaxArea;
    }
}