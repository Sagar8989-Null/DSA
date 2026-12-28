
import java.util.Arrays;

class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {

        int n = spells.length;
        int m = potions.length;

        int[][] indexedSpells = new int[n][2];

        for (int i = 0; i < n; i++) {
            indexedSpells[i][0] = spells[i];
            indexedSpells[i][1] = i;
        }

        Arrays.sort(indexedSpells, (a, b) ->
            Integer.compare(a[0], b[0])
        );

        Arrays.sort(potions);

        int[] ans = new int[n];
        int j = m - 1;

        for (int i = 0; i < n; i++) {
            int spell = indexedSpells[i][0];
            while (j >= 0 &&
                   (long) spell * potions[j] >= success) {
                j--;
            }
            ans[indexedSpells[i][1]] = m - 1 - j;
        }

        return ans;
    }
}
