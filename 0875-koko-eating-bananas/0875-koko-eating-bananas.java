class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1, high = Arrays.stream(piles).max().getAsInt();
        int k = high;

        while (low <= high) {
            int totaltime = 0;
            int mid = low + (high - low) / 2;

            for (int pile : piles) {
                totaltime += Math.ceil((double) pile / mid);
            }

            if (totaltime <= h) {
                k = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return k;
    }
}