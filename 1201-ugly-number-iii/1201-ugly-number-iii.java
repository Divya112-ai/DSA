class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        // Use long to prevent integer overflow during LCM and binary search calculations
        long la = a, lb = b, lc = c;
        
        long ab = lcm(la, lb);
        long bc = lcm(lb, lc);
        long ac = lcm(la, lc);
        long abc = lcm(la, bc);
        
        long left = 1;
        long right = 2_000_000_000L; // Given upper bound constraint
        
        while (left < right) {
            long mid = left + (right - left) / 2;
            
            // Inclusion-Exclusion Principle
            long count = (mid / la) + (mid / lb) + (mid / lc)
                       - (mid / ab) - (mid / bc) - (mid / ac)
                       + (mid / abc);
            
            if (count < n) {
                left = mid + 1;
            } else {
                // mid could be the answer, or a smaller valid number exists
                right = mid;
            }
        }
        
        return (int) left;
    }
    
    // Greatest Common Divisor using Euclidean algorithm
    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }
    
    // Least Common Multiple: (x / gcd) * y prevents intermediate overflow
    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}
