import java.util.Arrays;

// 2
public class HeightChecker {

    public static int heightChecker(int[] heights) {

        int n = heights.length;
        int[] original = new int[n];

        for (int i = 0; i < n; i++) {
            original[i] = heights[i];
        }


        for (int i = 0; i < n-1; i++) {

            for (int j = 0; j < n-1-i; j++) {

                if(heights[j] > heights[j+1]) {
                    int temp = heights[j];
                    heights[j] = heights[j+1];
                    heights[j+1] = temp;
                }

            }

        }

        int count = 0;
        for (int i = 0; i < heights.length; i++) {

            if(heights[i] != original[i]) {
                count++;
            }

        }

        return count;
    }

    public static void main(String[] args) {
        int ans = heightChecker(new int[] {1,1,4,2,1,3} );
        System.out.println(ans);
    }

}
