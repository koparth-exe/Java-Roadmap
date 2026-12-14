import java.util.Scanner;

class Codechef
{
    public static void main(String[] args) throws java.lang.Exception
    {
        // your code goes here
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int i = 1; i <= T; i++)
        {
            int A = sc.nextInt();
            int B = sc.nextInt();
            int C = sc.nextInt();
            int X = sc.nextInt();

            if (A + B >= X || A + C >= X || B + C >= X)
            {
                System.out.println("Yes");
            }
            else {
                System.out.println("No");
            }
        }
    }
}