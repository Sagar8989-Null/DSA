
import java.util.HashMap;

class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {

        HashMap<Character, Integer> M = new HashMap<>();


        for (char c : magazine.toCharArray()) {
            M.put(c, M.getOrDefault(c, 0) + 1);
        }

        for (char c : ransomNote.toCharArray()) {

            if (!M.containsKey(c) || M.get(c) == 0) {
                return false;
            }

            M.put(c, M.get(c) - 1);
        }

        return true;
    }
}
