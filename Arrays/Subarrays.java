package Arrays;

public class Subarrays {
    public static void subarrays(int numbers[]) {
        int total_subarrays = 0;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < numbers.length; i++) {
            int start = i;
            for (int j = i; j < numbers.length; j++) {
                int end = j;
                int sum = 0;
                for (int k = start; k <= end; k++) {
                    System.out.print(numbers[k] + " ");
                    sum += numbers[k];
                }
                total_subarrays++;
                System.err.println();
                System.out.print("Sum: " + sum);
                if (sum < min) {
                    min = sum;
                }
                if (sum > max) {
                    max = sum;
                }
                System.err.println();
            }
            System.err.println();
        }
        System.out.println("Total subarrays: " + total_subarrays);
        System.err.println("Minimum Sum: " + min);
        System.err.println("Maximum Sum: " + max);
    }
    public static void main(String[] args) {
        int numbers[] = {5,3,7,1,9};
        subarrays(numbers);
    }
}
