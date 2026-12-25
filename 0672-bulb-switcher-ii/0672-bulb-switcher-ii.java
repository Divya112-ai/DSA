class Solution {
    public int flipLights(int n, int presses) {
        // 0 presses means no bulbs change from their initial ON state
        if (presses == 0) {
            return 1;
        }
        
        // Only the first 3 bulbs determine the entire pattern
        if (n == 1) {
            return 2; // [ON] or [OFF]
        }
        
        if (n == 2) {
            // 1 press: [OFF, OFF], [ON, OFF], [OFF, ON] -> 3 states
            // 2+ presses: adds [ON, ON] (by pressing same button twice) -> 4 states
            return presses == 1 ? 3 : 4;
        }
        
        // For n >= 3:
        if (presses == 1) {
            return 4;
        }
        if (presses == 2) {
            return 7;
        }
        
        // For n >= 3 and presses >= 3, all 8 unique states are reachable
        return 8;
    }
}
