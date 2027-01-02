class Solution {
    public int secondHighest(String s) {
        int max=-1;
        int second_max=-1;

        for(int i=0;i<s.length() ;i++){
            char ch= s.charAt(i);

            if(Character.isDigit(ch)){
                int num = ch - '0';
                if(num > max) {
                    second_max=max;
                    max=num;   
                }else if(max > num && num > second_max){
                    second_max=num;
                }
            }
        }
        
            return second_max;
        
    }
}