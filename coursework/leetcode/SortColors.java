import java.util.Arrays;

// Q: 1
class SortColors {

    public static void sortColors(int[] nums) {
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

    }


    public static void main(String[] args) {

        int[] nums = {2,0,2,1,1,0};
        sortColors(nums);

    }
}