import java.util.Arrays;

// Q: 1
class SortColors {

    /*public static void sortColors(int[] nums) {
        // Bubble Sort
        int n = nums.length;

        for (int i = 0; i < n-1; i++) {

            for (int j = 0; j < n-1-i; j++) {

                if(nums[j] > nums[j+1]) {
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }

            }

        }

    }*/


    // Optimized way
    /*public static void sortColors(int[] nums) {

        int[] count = new int[3];

        *//*for (int i = 0; i < nums.length; i++) {
            count[nums[i]] = ++count[nums[i]];
        }*//*

        for(int c : nums) {
            count[c]++;
        }

//        System.out.println(Arrays.toString(count));

        int k = 0;
        for (int i = 0; i < count.length; i++) {

            for (int j = 0; j < count[i]; j++) {
                nums[k] = i;
                k++;
            }

        }

//        System.out.println(Arrays.toString(nums));

    }*/

    // Dutch National Flag Algorithm / Three-Way Partitioning
    public static void sortColors(int[] nums) {

        int n = nums.length;
        int low = 0, mid = 0, high = n-1;

        while (mid <= high) {

            if(nums[mid] == 0) {
                swap(nums, mid, low);
                mid++;
                low++;
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                swap(nums, mid, high);
                high--;
            }
        }

        System.out.println(Arrays.toString(nums));

    }

    static void swap(int[] nums, int i, int j) {

        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;

    }

    public static void main(String[] args) {

        int[] nums = {2,0,2,1,1,0};
        sortColors(nums);

    }
}