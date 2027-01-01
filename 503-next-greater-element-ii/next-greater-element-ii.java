class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        Deque<Integer> st = new ArrayDeque<>();
        int[] ans = new int[n];

        for (int i = 2 * n - 1; i >= 0; i--) {
            int index = i % n;
            while (!st.isEmpty() && nums[st.peek()] <= nums[index]) {
                st.pop();
            }

            if (i < n) {
                ans[index] = st.isEmpty() ? -1 : nums[st.peek()];
            }

            st.push(index);
        }
        return ans;
    }
}