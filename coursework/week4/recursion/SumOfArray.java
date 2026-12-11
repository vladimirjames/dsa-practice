package recursion;

public class SumOfArray {

    static int sumOfArray(int[] nums, int size, int i) {

        if(i >= size) {
            return 0;
        }

        return nums[i] + sumOfArray(nums, size, i+1);

    }

    public static void main(String[] args) {

        System.out.println(sumOfArray(new int[] {1,2,3}, 3,0));

    }
}
