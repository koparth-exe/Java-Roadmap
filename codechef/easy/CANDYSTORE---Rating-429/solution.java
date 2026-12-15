import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int X = scanner.nextInt();
            int Y = scanner.nextInt();
            // Your code goes here
            if (Y <= X)
            {
                System.out.println(Y);
            }
            else {
                System.out.println(X + (2 * (Y - X)));
            }
        }
    }
}
