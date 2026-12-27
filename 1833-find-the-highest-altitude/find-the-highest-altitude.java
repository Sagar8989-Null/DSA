class Solution {
    public int largestAltitude(int[] gain) {
        
        int Max_alt = 0;
        int curr = 0;
        
        for (int i = 0; i < gain.length;i++){
            curr = curr + gain[i];
            Max_alt = Math.max(Max_alt, curr);
        }

        return Max_alt;

    }
}