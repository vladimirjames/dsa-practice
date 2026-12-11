package recursion;

public class SearchInArray {

    static int searchElement(int[] nums, int size, int i, int target) {

        if(i == size) {
            return -1;
        }

        if(nums[i] == target) {
            return i;
        } else {
            return searchElement(nums, size, i+1, target);
        }

    }

    public static void main(String[] args) {

        System.out.println(searchElement(new int[] {1,2,3,4,5,6,7}, 7, 0,4));

    }
}
