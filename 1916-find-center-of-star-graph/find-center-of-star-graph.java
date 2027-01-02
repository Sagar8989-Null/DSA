class Solution {
    public int findCenter(int[][] edges) {

        int m = edges.length;
        int n = edges[0].length;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                map.put(
                    edges[i][j],
                    map.getOrDefault(edges[i][j], 0) + 1
                );
            }
        }

        for (int key : map.keySet()) {
            if (map.get(key) == m) {
                return key;
            }
        }

        return -1;
    }
}