class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v == 0) continue;

            int l = Math.max(0, i - v);
            int r = Math.min(n - 1, i + v);

            diff[l]++;
            diff[r + 1]--;
        }

        for (int i = 1; i <= n; i++) {
            diff[i] += diff[i - 1];
        }

        int ans = 0;
        int len = 0;

        for (int i = 0; i < n; i++) {
            if (diff[i] == 0) {
                len++;
            } else {
                ans += (len + 2) / 3;
                len = 0;
            }
        }

        ans += (len + 2) / 3;

        return ans;
    }
}