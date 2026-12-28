class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int addedBulbs = 0;
        int activeLights = 0;
        int i = 0;

        while (i < n) {
            activeLights += diff[i];

            if (activeLights > 0) {
                i++;
            } else {
                addedBulbs++;
                
                for (int step = 1; step < 3 && i + step < n; step++) {
                    activeLights += diff[i + step];
                }
                i += 3;
            }
        }

        return addedBulbs;
    }
}