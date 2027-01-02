class Solution {
    public int secondHighest(String s) {
        
        int F,S; 
        F = S = -1; 

        for(char c : s.toCharArray()){
            if (Character.isDigit(c)){
                int value = Character.getNumericValue(c);
                if ( value > F ){
                    S = F;
                    F = value; 
                }else if(value > S && value < F){
                    S = value;
                }
            }
        }   

        return S;
    }
}