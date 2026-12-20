class Solution {
    public int trap(int[] height) {
        Deque<Integer> st = new ArrayDeque<>();
        int n=height.length;
        int ans=0;

        for(int i=0 ; i< n ; i++){
            while(!st.isEmpty() && height[st.peek()] < height[i]){
                int bottom=st.pop();
                if(st.isEmpty()){
                    break;
                }
                int left = st.peek();
                int right = i ;
                int width=  right - left -1 ;
                int bounded_height =Math.min(height[left],height[right]) - height[bottom];
                int water = width * bounded_height;

                if(water >= 0){
                   ans += water;
                }
                
            }st.push(i);
        }return ans ;
    }
}