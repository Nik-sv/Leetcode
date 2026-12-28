class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Record existing bulb ranges
        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Calculate prefix sum
        int sum = 0;
        boolean[] visible = new boolean[n];

        for (int i = 0; i < n; i++) {

            sum += diff[i];

            visible[i] = sum > 0;
        }

        // Step 3: Greedily install bulbs
        int ans = 0;

        for (int i = 0; i < n; i++) {

            if (!visible[i]) {

                ans++;

                int pos = Math.min(n - 1, i + 1);

                for (int j = Math.max(0, pos - 1);
                     j <= Math.min(n - 1, pos + 1); j++) {

                    visible[j] = true;
                }
            }
        }

        return ans;
    }
}