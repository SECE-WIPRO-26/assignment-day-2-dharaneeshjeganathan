import java.util.Scanner;

public class SecondLastDigit {
    // Function to return second last digit
    public static int getSecondLastDigit(int num) {
        num = Math.abs(num);

        if (num < 10) // single-digit number
            return -1;

        return (num / 10) % 10;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("Second Last Digit: " + getSecondLastDigit(n));
        sc.close();
    }
}