class Solution03 {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int length = flowerbed.length;

        for (int i = 0; i < length && n > 0; i++) {

            // Check only empty plots
            if (flowerbed[i] == 0) {
                int left = (i == 0) ? 0 : flowerbed[i - 1];
                int right = (i == length - 1) ? 0 : flowerbed[i + 1];

                // If both neighbors are empty or out of bounds
                if (left == 0 && right == 0) {
                    flowerbed[i] = 1;
                    n = n - 1;
                }
            }
        }

        return n == 0;
    }
}
