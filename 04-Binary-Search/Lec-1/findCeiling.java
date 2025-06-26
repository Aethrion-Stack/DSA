
/* "The floor of x is the largest element in the array which is smaller than or equal to x.
    The ceiling of x is the smallest element in the array greater than or equal to x.
    If no floor or ceil exists, output -1."
 */
class Solution {

    // Find floor: largest element <= x
    public int findFloor(int[] nums, int x) {
        int low = 0, high = nums.length - 1;
        int floor = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] <= x) {
                floor = nums[mid]; // Potential floor
                low = mid + 1; // Try to find a larger one
            } else {
                high = mid - 1;
            }
        }

        return floor;
    }

    // Find ceil: smallest element >= x
    public int findCeil(int[] nums, int x) {
        int low = 0, high = nums.length - 1;
        int ceil = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] >= x) {
                ceil = nums[mid]; // Potential ceil
                high = mid - 1; // Try to find a smaller one
            } else {
                low = mid + 1;
            }
        }

        return ceil;
    }

    public int[] getFloorAndCeil(int[] nums, int x) {
        int[] result = new int[2];
        result[0] = findFloor(nums, x);
        result[1] = findCeil(nums, x);
        return result;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] nums = { 1, 2, 4, 6, 10 };
        int x = 5;
        int[] res = sol.getFloorAndCeil(nums, x);
        System.out.println("Floor: " + res[0] + ", Ceil: " + res[1]);

        x = 0;
        res = sol.getFloorAndCeil(nums, x);
        System.out.println("Floor: " + res[0] + ", Ceil: " + res[1]);

        x = 11;
        res = sol.getFloorAndCeil(nums, x);
        System.out.println("Floor: " + res[0] + ", Ceil: " + res[1]);
    }
}

/*
 * class Solution {
 * // Function to find the floor of x
 * public static int findFloor(int[] arr, int x) {
 * int n = arr.length;
 * int low = 0, high = n - 1;
 * int floor = -1;
 * 
 * while (low <= high) {
 * int mid = (low + high) / 2;
 * 
 * if (x < arr[mid]) {
 * high = mid - 1;
 * } else if (x > arr[mid]) {
 * floor = arr[mid]; // Update floor since arr[mid] < x
 * low = mid + 1;
 * } else {
 * return arr[mid]; // x is found, so it's both floor and ceiling
 * }
 * }
 * return floor; // Return the largest element <= x, or -1 if not found
 * }
 * 
 * // Function to find the ceiling of x
 * public static int findCeiling(int[] arr, int x) {
 * int n = arr.length;
 * int low = 0, high = n - 1;
 * int ceiling = -1;
 * 
 * while (low <= high) {
 * int mid = (low + high) / 2;
 * 
 * if (x < arr[mid]) {
 * ceiling = arr[mid]; // Update ceiling since arr[mid] > x
 * high = mid - 1;
 * } else if (x > arr[mid]) {
 * low = mid + 1;
 * } else {
 * return arr[mid]; // x is found, so it's both floor and ceiling
 * }
 * }
 * return ceiling; // Return the smallest element >= x, or -1 if not found
 * }
 * 
 * // Main method to test the floor and ceiling functions
 * public static void main(String[] args) {
 * int[] arr = {1, 2, 8, 10, 10, 12, 19};
 * int x = 5;
 * 
 * int floor = findFloor(arr, x);
 * int ceiling = findCeiling(arr, x);
 * 
 * System.out.println("Floor of " + x + " is: " + floor);
 * System.out.println("Ceiling of " + x + " is: " + ceiling);
 * }
 * }
 */