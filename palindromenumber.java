
import java.util.*;

public class palindromenumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int x = sc.nextInt();

        int original = x;
        int reversed = 0;

        if (x < 0) {
            System.out.println("false");
        } else {
            while (x > 0) {

                int digit = x % 10;

                reversed = reversed * 10 + digit;

                x = x / 10;
            }

            if (original == reversed) {
                System.out.println("true");
            } else {
                System.out.println("false");
            }
        }

        sc.close();
    }
}
