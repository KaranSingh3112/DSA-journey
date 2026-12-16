package Arrays;
public class LargestInArray {
    public static int getLargest(int num[]){
        int largestNumber = Integer.MIN_VALUE; //i.e. Minus Infinity
        for(int i=0; i<num.length; i++){
            if(num[i] >= largestNumber){
                largestNumber = num[i];
            }
        }
        return largestNumber;

    }
    public static void main(String args[]){
        int num[] = {23, 45, 53, 25, 12};
        System.out.print(getLargest(num));
    }
}
