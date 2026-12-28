
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Mark existing bulb ranges
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int count = 0;
        int active = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];

            if (active == 0) {
                // Place an additional bulb as far right as possible
                int pos = Math.min(i + 1, n - 1);

                int l = Math.max(0, pos - 1);
                int r = Math.min(n - 1, pos + 1);

                count++;

                // Update illumination for future positions
                diff[l]++;
                diff[r + 1]--;
                
                // The new bulb covers current position i
                active++;
            }
        }

        return count;
    }
}
