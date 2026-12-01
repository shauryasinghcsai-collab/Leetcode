class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long la = a;
        long lb = b;
        long lc = c;
        long ab = lcm(la, lb);
        long bc = lcm(lb, lc);
        long ac = lcm(la, lc);
        long abc = lcm(ab, lc);

        long low = 1;
        long high = 2_000_000_000L;

        while (low < high) {
            long mid = low + (high - low) / 2;
            long count = countUgly(mid, la, lb, lc, ab, bc, ac, abc);
            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    private long countUgly(long x, long a, long b, long c, long ab, long bc, long ac, long abc) {
        long res = x / a + x / b + x / c;
        if (ab > 0) res -= x / ab;
        if (bc > 0) res -= x / bc;
        if (ac > 0) res -= x / ac;
        if (abc > 0) res += x / abc;
        return res;
    }

    private long lcm(long x, long y) {
        if (x == 0 || y == 0) {
            return 0;
        }
        long g = gcd(x, y);
        long div = x / g;
        if (y > Long.MAX_VALUE / div) {
            return 0;
        }
        return div * y;
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }
}