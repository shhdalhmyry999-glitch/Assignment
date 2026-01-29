package Assignment_1;

import java.util.Random;

public class Q2_RemoveRandom {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40};
        Random r = new Random();
        int index = r.nextInt(arr.length);

        int[] newArr = new int[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++)
            if (i != index) newArr[j++] = arr[i];

        for (int x : newArr)
            System.out.print(x + " ");
    }
}
