import java.util.Arrays;

public class MergeSortedArray {

    public static void merge(int[] nums1, int m, int[] nums2, int n) {

        int k = 0;
        for (int i = m; i < nums1.length; i++) {

            nums1[i] = nums2[k++];

        }


        for (int i = 0; i < nums1.length - 1; i++) {

            for (int j = 0; j < nums1.length - 1 - i; j++) {

                if (nums1[j] > nums1[j + 1]) {
                    int temp = nums1[j];
                    nums1[j] = nums1[j + 1];
                    nums1[j + 1] = temp;
                }

            }

        }

    }


    public static void main(String[] args) {

        int[] num1 = {1,2,3,0,0,0};
        int[] num2 = {2,5,6};
        int m = 3, n = 3;

        merge(num1, m, num2, n);

    }
}
