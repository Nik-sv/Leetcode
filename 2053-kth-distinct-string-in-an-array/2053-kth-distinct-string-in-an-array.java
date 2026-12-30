class Solution {
    public String kthDistinct(String[] arr, int k) {

        Set<String> seen = new HashSet<>();
        Set<String> duplicate = new HashSet<>();

        // Step 1: Identify duplicates
        for (String s : arr) {

            if (!seen.add(s)) {
                duplicate.add(s);
            }
        }

        // Step 2: Find kth distinct
        for (String s : arr) {

            if (!duplicate.contains(s)) {

                k--;

                if (k == 0) {
                    return s;
                }
            }
        }

        return "";
    }
}