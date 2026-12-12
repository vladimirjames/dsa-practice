package recursion;

public class PrintDivisors {

    static void printDivisors(int n, int i) {


        if(i == 0) {
            return;
        }

        printDivisors(n, i-1);

        if(n%i == 0) {
            System.out.println(i);
        }

    }

    public static void main(String[] args) {

        printDivisors(12,12);

    }
}
