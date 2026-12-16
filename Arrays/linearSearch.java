package Arrays;

public class linearSearch {
    public static int LinearSearch(int num[], int key) {
        for (int i = 0; i < num.length; i++) {
            if (num[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String args[]) {
        int num[] = { 2, 4, 6, 8, 10, 12, 14, 16 };
        int key = 2;
        int index = LinearSearch(num, key);
        if(index == -1){
            System.out.println("NOT FOUND!!!");
        }else{
            System.out.println("Your key " + key + " is at index " + index);
        }
        
    }
}
