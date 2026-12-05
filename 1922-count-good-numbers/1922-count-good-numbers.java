class Solution {
    private static final long MOD = 1_000_000_007;

    public int countGoodNumbers(long n) {
        long evenPositions = (n + 1) / 2;
        long oddPositions = n / 2;

        long evenWays = modularPow(5, evenPositions);
        long oddWays = modularPow(4, oddPositions);

        return (int) ((evenWays * oddWays) % MOD);
    }

    private long modularPow(long base, long exp) {
        long result = 1;
        base %= MOD;

        while (exp > 0) {
            // If exp is odd, multiply base with result
            if ((exp & 1) == 1) {
                result = (result * base) % MOD;
            }
            // Square the base and halve the exponent
            base = (base * base) % MOD;
            exp >>= 1;
        }

        return result;
    }
}