class Solution {
    
    public int longestArithmetic(int[] nums) {
    int n = nums.length;
    if (n <= 2) {
        return n;
    }

    // pref[i] or suf[i] represents: {length, difference}
    int[][] pref = new int[n][2];
    int[][] suf = new int[n][2];

    pref[0][0] = 1;
    pref[0][1] = 0;
    pref[1][0] = 2;
    pref[1][1] = nums[1] - nums[0];

    for (int i = 2; i < n; i++) {
        int d = nums[i] - nums[i - 1];
        if (d == pref[i - 1][1]) {
            pref[i][0] = pref[i - 1][0] + 1;
            pref[i][1] = d;
        } else {
            pref[i][0] = 2;
            pref[i][1] = d;
        }
    }

    suf[n - 1][0] = 1;
    suf[n - 1][1] = 0;
    suf[n - 2][0] = 2;
    suf[n - 2][1] = nums[n - 1] - nums[n - 2];

    for (int i = n - 3; i >= 0; i--) {
        int d = nums[i + 1] - nums[i];
        if (d == suf[i + 1][1]) {
            suf[i][0] = suf[i + 1][0] + 1;
            suf[i][1] = d;
        } else {
            suf[i][0] = 2;
            suf[i][1] = d;
        }
    }

    int ans = Math.min(3, n);
    for (int i = 0; i < n; i++) {
        ans = Math.max(ans, pref[i][0] + suf[i][0] - 1);
        if (i > 0) {
            ans = Math.max(ans, pref[i - 1][0] + 1);
        }
        if (i < n - 1) {
            ans = Math.max(ans, suf[i + 1][0] + 1);
        }

        if (i > 0 && i < n - 1) {
            int dif = nums[i + 1] - nums[i - 1];
            if (dif % 2 == 0) {
                int d = dif / 2;
                if (pref[i - 1][1] == d && suf[i + 1][1] == d) {
                    ans = Math.max(ans, pref[i - 1][0] + 1 + suf[i + 1][0]);
                } else if (pref[i - 1][1] == d) {
                    ans = Math.max(ans, pref[i - 1][0] + 2);
                } else if (suf[i + 1][1] == d) {
                    ans = Math.max(ans, suf[i + 1][0] + 2);
                } else {
                    ans = Math.max(ans, 1 + Math.max(pref[i - 1][0], suf[i + 1][0]));
                }
            } else {
                ans = Math.max(ans, 1 + Math.max(pref[i - 1][0], suf[i + 1][0]));
            }
        }
    }

    return ans;
}
}