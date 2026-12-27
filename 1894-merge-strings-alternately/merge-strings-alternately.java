class Solution {
    public String mergeAlternately(String word1, String word2) {
        
        int w1 = word1.length();
        int w2 = word2.length();

        StringBuilder sb = new StringBuilder();

        int n = Math.max(w1,w2);
        
        for (int i = 0; i < n; i++){
            if (i < w1){
                sb.append(word1.charAt(i));
            }

            if(i < w2){
                sb.append(word2.charAt(i));
            }
        }  

        return sb.toString();
    }
}