package sortingBasics;

import java.util.Arrays;

public class BubbleSort {

    public static void main(String[] args) {

        int[] arr = {4,3,6,1,2,5};
        boolean swapped = true;

        for (int i = 0; i < arr.length - 1; i++) {

            swapped = false;

            for (int j = 0; j < arr.length - 1 - i; j++) {

                if(arr[j] > arr[j+1]) {

                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;

                    swapped = true;
                }
            }

            if(!swapped) {
                break;
            }

        }

        System.out.println(Arrays.toString(arr));

    }
}
