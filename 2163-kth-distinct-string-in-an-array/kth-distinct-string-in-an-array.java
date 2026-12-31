class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        int a=0;
        for(String c : arr ){
            map.put(c , map.getOrDefault(c,0)+1);
        }

        for(int i=0;i<arr.length;i++){
            if(map.get(arr[i])==1){
               a++;
               if(a==k){
                return arr[i];
               }
            }
        }return "";
    }
}