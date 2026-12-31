class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] count=new int[101];
        for(int i : bulbs){
            count[i]++;
        }
        List<Integer> res = new ArrayList<>();
        for(int i=1 ; i<=100;i++){
            if(count[i] % 2 != 0){
                res.add(i);
            }
        }
        return res;
    }
}