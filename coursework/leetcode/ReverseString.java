import java.util.Arrays;

public class ReverseString {

    public static void reverseString(char[] s) {
        reverse(s, 0, s.length-1);
    }

    static void reverse(char[] s, int start, int end) {

        if(start >= end) {
            return;
        }

        swap(s, start, end);

        reverse(s, ++start, --end);

    }

    static void swap(char[] s, int start, int end) {

        char temp = s[start];
        s[start] = s[end];
        s[end] = temp;

    }

    public static void main(String[] args) {

        char[] s = {'h', 'e', 'l', 'l', 'o'};
        reverseString(s);

        System.out.println(Arrays.toString(s));

    }
}
