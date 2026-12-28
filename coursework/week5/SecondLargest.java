public class SecondLargest { // GFG

    public static int getSecondLargest(int[] arr) {

        int max = -1;
        int secondMax = -1;

        for (int i = 0; i < arr.length; i++) {

            if(arr[i] > max) {
                max = arr[i];
            }

        }

        for (int i = 0; i < arr.length; i++) {

            if(arr[i] > secondMax && arr[i] != max) {
                secondMax = arr[i];
            }

        }

        return secondMax;
    }

    public static void main(String[] args) {

        int[] arr = {12, 35, 1, 10, 34, 1};
        int ans = getSecondLargest(arr);
        System.out.println(ans);


    }
}
