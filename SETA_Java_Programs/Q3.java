import java.util.Scanner;

class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Math.abs(sc.nextInt());
        int last = n % 10;

        while (n >= 10) {
            n = n / 10;
        }

        int first = n;

        System.out.println("First Digit: " + first);
        System.out.println("Last Digit: " + last);
    }
}
