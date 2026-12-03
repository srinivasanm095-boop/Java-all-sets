import java.util.Scanner;

class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double principal = sc.nextDouble();
        double rate = sc.nextDouble();
        double time = sc.nextDouble();

        double interest = (principal * rate * time) / 100;
        double total = principal + interest;

        System.out.println("Simple Interest: " + interest);
        System.out.println("Total Repayment: " + total);
    }
}
