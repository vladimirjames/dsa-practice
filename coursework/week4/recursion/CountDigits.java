package recursion;
/*Write a recursive algorithm to find the count of digits in a number.
Example:
Input: 353445
Outpput: 6
Example 2 :
Input: 53543
Output: 5*/
public class CountDigits {

    static int count(int n) {

        if(n%10 == n) {
            return 1;
        }

        return 1 + count(n/10);
    }

    public static void main(String[] args) {

        System.out.println(count(-42));

    }
}
