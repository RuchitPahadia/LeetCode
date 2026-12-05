class Solution {
    public int[] searchRange(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;
        int lb = -1, hb = nums.length;
        int[] res = { -1, -1 };
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] >= target) {
                r = mid - 1;
                lb = mid;
            } else {
                l = mid + 1;
            }
        }
        if (lb == -1 || nums[lb] != target) {
            return res;
        }
        l = 0;
        r = nums.length - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] > target) {
                r = mid - 1;
                hb = mid;
            } else {
                l = mid + 1;
            }
        }
        res[0] = lb;
        res[1] = hb - 1;
        return res;
    }
}