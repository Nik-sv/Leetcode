import java.util.Arrays;

class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {

        int n = arr1.length;

        int[] result = new int[n];
        boolean[] used = new boolean[n];

        int index = 0;

        // Step 1: Follow arr2 order
        for (int i = 0; i < arr2.length; i++) {

            for (int j = 0; j < n; j++) {

                if (arr1[j] == arr2[i] && !used[j]) {

                    result[index] = arr1[j];
                    index++;

                    used[j] = true;
                }
            }
        }

        // Step 2: Store remaining elements
        int[] remaining = new int[n - index];

        int k = 0;

        for (int i = 0; i < n; i++) {

            if (!used[i]) {
                remaining[k] = arr1[i];
                k++;
            }
        }

        // Step 3: Sort remaining elements
        Arrays.sort(remaining);

        // Step 4: Add remaining elements
        for (int i = 0; i < remaining.length; i++) {

            result[index] = remaining[i];
            index++;
        }

        return result;
    }
}