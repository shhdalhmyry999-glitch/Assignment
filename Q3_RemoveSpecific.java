package Assignment_1;

public class Q3_RemoveSpecific {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int remove = 3;

        int count = 0;
        for (int x : arr)
            if (x != remove) count++;

        int[] newArr = new int[count];
        int j = 0;
        for (int x : arr)
            if (x != remove) newArr[j++] = x;

        for (int x : newArr)
            System.out.print(x + " ");
    }
}