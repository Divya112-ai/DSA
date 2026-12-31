class Solution {
    public int findCenter(int[][] edges) {
       int u1 = edges[0][0];
        int v1 = edges[0][1];
        
        // Extract the two nodes from the second edge
        int u2 = edges[1][0];
        int v2 = edges[1][1];
        
        // The node shared between the first two edges is the center
        if (u1 == u2 || u1 == v2) {
            return u1;
        }
        return v1; 
    }
}