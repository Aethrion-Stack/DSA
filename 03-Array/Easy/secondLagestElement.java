/* Correct Code */
class Solution {
    public int secondLargestElement(int[] nums) {
        int firstMax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        // If array has less than 2 elements, we can't find second largest
        if (nums.length < 2) {
            return -1;
        }

        for (int i = 0; i < nums.length; i++) {
            // If current number is greater than firstMax,
            // update both firstMax and secondMax
            if (nums[i] > firstMax) {
                secondMax = firstMax; // Push old firstMax to secondMax
                firstMax = nums[i];   // Update firstMax to new max
            } 
            // If current number is not equal to firstMax (to avoid duplicates)
            // and is greater than secondMax, update secondMax
            else if (nums[i] > secondMax && nums[i] != firstMax) {
                secondMax = nums[i];
            }
        }

        // If secondMax was never updated (still at Integer.MIN_VALUE),
        // it means no valid second largest was found → return -1
        return (secondMax == Integer.MIN_VALUE) ? -1 : secondMax;
    }
}

// class Solution {
//     public static int secondlargest(int[] arr) {
//         int lcount = arr[0];
//         int scount = arr[0];
//         for (int i = 1; i < arr.length; i++) {
//             if (arr[i] > lcount) {
//                 lcount = arr[i];  
//             }
//         }
//         System.out.println("Largest number is: " + lcount);
//         for (int i = 1; i < arr.length; i++) {
//             if ( arr[i+1] > scount && arr[i+1] < lcount ) {
//                 scount = arr[i+1];  
//             }
//         }
//         System.out.println("Second largest element is " + scount);
//        return scount; 
       
//     }
// }
// public class secondLagestElement {
//     public static void main(String[] args) {
//        // int n=5;
//         int arr[]={1,4,5,3,7};
//         Solution.secondlargest(arr);
//     }
// }
