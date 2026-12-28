class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Record existing illumination intervals using a difference array
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Build coverage array via prefix sums
        boolean[] isLit = new boolean[n];
        int activeLights = 0;
        for (int i = 0; i < n; i++) {
            activeLights += diff[i];
            if (activeLights > 0) {
                isLit[i] = true;
            }
        }

        // Step 3: Greedily cover unlit positions with bulbs of radius 1 (span of 3)
        int addedBulbs = 0;
        int i = 0;
        while (i < n) {
            if (!isLit[i]) {
                addedBulbs++;
                // Placing a bulb at i + 1 illuminates i, i + 1, and i + 2
                i += 3;
            } else {
                i++;
            }
        }

        return addedBulbs;
    }
}
