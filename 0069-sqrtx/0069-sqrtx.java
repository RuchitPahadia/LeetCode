class Solution {
    public int mySqrt(int x) {
        int l = 0;
        int r = x;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            long sq = (long) mid * mid;
            if (sq == x) {
                return mid;
            }
            if (sq > x) {
                r = mid - 1;
            }
            if (sq < x) {
                l = mid + 1;
            }
        }
        return r;
    }
}