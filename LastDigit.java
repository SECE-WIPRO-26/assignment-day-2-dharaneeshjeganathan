import java.util.Scanner;

public class LastDigit {
    // Function to return last digit
    public static int getLastDigit(int num) {
        num = Math.abs(num);
        return num % 10;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("Last Digit: " + getLastDigit(n));
        sc.close();
    }
}