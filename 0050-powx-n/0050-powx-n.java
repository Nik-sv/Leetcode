class Solution {
    public double myPow(double x, int n) {
        if (n == 0) return 1.0; // Base case

        // Handling negative exponent
        if (n < 0) {
            x = 1 / x;
            // Edge case: If n = Integer.MIN_VALUE (-2^31), making it positive overflows.
            n = -(n + 1);  // Convert to positive safely
            return x * myPow(x, n); // Multiply once to compensate for +1 shift
        }

        double half = myPow(x, n / 2); // Recursively compute x^(n/2)

        if (n % 2 == 0) {
            return half * half;
        } else {
            return half * half * x;
        }
    }
}