package Arrays;

// // Brute force:- It has time complexity of O(n**3) which is bad so we use another method called Prefix Sum

// public class Subarrays {
//     public static void subarrays(int numbers[]) {
//         int total_subarrays = 0;
//         int max = Integer.MIN_VALUE;
//         int min = Integer.MAX_VALUE;

//         for (int i = 0; i < numbers.length; i++) {
//             int start = i;
//             for (int j = i; j < numbers.length; j++) {
//                 int end = j;
//                 int sum = 0;
//                 for (int k = start; k <= end; k++) {
//                     System.out.print(numbers[k] + " ");
//                     sum += numbers[k];
//                 }
//                 total_subarrays++;
//                 System.err.println();
//                 System.out.print("Sum: " + sum);
//                 if (sum < min) {
//                     min = sum;
//                 }
//                 if (sum > max) {
//                     max = sum;
//                 }
//                 System.err.println();
//             }
//             System.err.println();
//         }
//         System.out.println("Total subarrays: " + total_subarrays);
//         System.err.println("Minimum Sum: " + min);
//         System.err.println("Maximum Sum: " + max);
//     }
//     public static void main(String[] args) {
//         int numbers[] = {5,-3,7,-1,9};
//         subarrays(numbers);
//     }
// }


// Prefix Subarray sum
// public class Subarrays {
//     public static void subarraysPrefix(int numbers[]) {
//         int max = Integer.MIN_VALUE;
//         int prefix[] = new int[numbers.length];
//         prefix[0] = numbers[0];
//         //Calculate prefix
//         for (int i = 1; i < prefix.length; i++) {
//             prefix[i] = prefix[i-1] + numbers[i];
//         }

//         for (int i = 0; i < numbers.length; i++) {
//             int start = i;
//             for (int j = i; j < numbers.length; j++) {
//                 int end = j;
//                 int sum = start==0 ? prefix[end] : prefix[end] - prefix[start-1]; //Formula
//                 if (sum > max) {
//                     max = sum;
//                 }
//             }
//         }
//         System.err.println("Maximum Sum: " + max);
//     }
//     public static void main(String[] args) {
//         int numbers[] = {1, -2, 6, -1, 3};
//         subarraysPrefix(numbers);
//     }
// }


//Kadane's Algorithm
public class Subarrays {
    public static void kadane(int numbers[]) {
        int max = Integer.MIN_VALUE;
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];
            if (sum < 0) {
                sum =0;
            }
            max = Math.max(sum, max);
        }
        System.err.println("Maximum Sum: " + max);
    }
    public static void main(String[] args) {
        int numbers[] = {1, -2, 6, -1, 3};
        kadane(numbers);
    }
}
