class Solution {
    public long appealSum(String s) {

        int[] last = new int[26];
        Arrays.fill(last, -1);

        long total = 0;
        long result = 0;

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            total += i - last[idx];
            result += total;
            last[idx] = i;
        }

        return result;
    }
}