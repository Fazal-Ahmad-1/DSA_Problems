class Solution {
    public int minLights(int[] lights) {
        int l = lights.length;
        int[] a = new int[l + 1];

        // Mark the illumination ranges
        for (int i = 0; i < l; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = (int) Math.min(l - 1L, (long) i + lights[i]);

                a[left]++;
                a[right + 1]--;
            }
        }

        // Calculate prefix sum
        for (int i = 1; i < l; i++) {
            a[i] += a[i - 1];
        }

        // Count additional lights using greedy approach
        int c = 0;

        for (int i = 0; i < l; i++) {
            if (a[i] == 0) {
                c++;
                i += 2;
            }
        }

        return c;
    }
}