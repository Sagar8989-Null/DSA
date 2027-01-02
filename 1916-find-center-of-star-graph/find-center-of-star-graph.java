class Solution {
    public int findCenter(int[][] edges) {

        if (edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]) {
            return edges[0][0];
        }
        return edges[0][1];

        // if it is a Star Graph the center node will be in every subarray so check any two 
        // since it hash to be in 0th or 1st idx of a subarray apply conditions

    }
}