package Arrays;

public class BinarySearch {
    public static int binarySearch(int array[], int key) {
        int start = 0;
        int end = array.length-1;

        while (start<=end) {
            int mid = (start+end)/2;
            if (array[mid] == key) {
                return mid;
            }else if (array[mid] > key) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return -1;
    }

    public static void main(String args[]){
        int array[] = {2, 4, 6, 8, 12, 15, 18};
        int key = 18;
        if (binarySearch(array, key)==-1) {
            System.out.println("Not Found in the array!!!");
        }else{
            System.out.println("Element is found at index: " + binarySearch(array, key));
        }
    }
}
