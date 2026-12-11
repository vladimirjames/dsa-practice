package recursion;

public class PrintElementsInArray {

    static void print(int[] nums, int size, int i) {

        if(i == size) {
            return;
        }

        System.out.println(nums[i]);
        print(nums, size, i+1);

    }

    public static void main(String[] args) {

        print(new int[]{1,2,3,4,5}, 5, 0);

    }
}
