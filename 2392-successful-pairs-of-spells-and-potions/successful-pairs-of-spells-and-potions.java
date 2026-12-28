
import java.util.Arrays;

class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
       
        int n = spells.length;
        int m = potions.length;
       
        int maxPotion = 0;
        for (int i = 0; i < m; i++) {
            if (potions[i] > maxPotion) {
                maxPotion = potions[i];
            }
        }
    
        int[] count = new int[maxPotion + 1];
        for (int i = 0; i < m; i++) {
            count[potions[i]]++;
        }
    
        for (int i = maxPotion - 1; i >= 1; i--) {
            count[i] += count[i + 1];
        }

        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            long minPotion = (success + spells[i] - 1) / spells[i];
            if (minPotion <= maxPotion) {
                ans[i] = count[(int) minPotion];
            }
        }
        return ans;
    }
}
