package recursion;
/*Write a recursive program to find the sum of digits of a number.
Example:
Input: 342
Output: 9
Example 2:
Input: 34534
Ouput: 19*/
public class SumOfDigits {

    static int countSum(int n) {

        if(n%10 == n) {
            return n;
        }

        return n%10 + countSum(n/10);

    }

    public static void main(String[] args) {

        System.out.println(countSum(342));

    }
}
