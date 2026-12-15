import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();

        for (int i = 1; i <= T; i++) {
            int x = scanner.nextInt();
            // Your code goes here
            System.out.println(x * 10);
        }
    }
}