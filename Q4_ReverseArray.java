package Assignment_1;

public class Q4_ReverseArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};

        for (int i = 0; i < arr.length / 2; i++) {
            int t = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = t;
        }

        for (int x : arr)
            System.out.print(x + " ");
    }
}
