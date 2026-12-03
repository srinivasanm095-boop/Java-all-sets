import java.util.Scanner;

class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int correctPin = 1234;
        boolean access = false;

        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("Enter 4-digit PIN: ");
            int enteredPin = sc.nextInt();

            if (enteredPin == correctPin) {
                System.out.println("Access Granted");
                access = true;
                break;
            } else {
                int remaining = 3 - attempt;
                if (remaining > 0) {
                    System.out.println("Incorrect PIN. Remaining attempts: " + remaining);
                }
            }
        }

        if (!access) {
            System.out.println("Account Temporarily Locked");
        }
    }
}
