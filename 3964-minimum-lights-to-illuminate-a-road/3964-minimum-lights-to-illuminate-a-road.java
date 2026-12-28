class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;

        int[] diff = new int[n + 1];

        // Step 1: Mark existing bulb coverage
        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int sum = 0;
        int ans = 0;

        // Step 2: Process every position
        for (int i = 0; i < n; i++) {

            sum += diff[i];

            // Position is not illuminated
            if (sum == 0) {

                ans++;

                // Install bulb as far right as possible
                int pos = Math.min(n - 1, i + 1);

                int right = Math.min(n - 1, pos + 1);

                // New bulb starts covering current position
                sum++;

                // Stop its illumination after right
                diff[right + 1]--;
            }
        }

        return ans;
    }
}