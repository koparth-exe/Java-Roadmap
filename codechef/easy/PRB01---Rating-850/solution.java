import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main(String[] args) throws java.lang.Exception
    {
        // your code goes here
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int i = 1; i <= T; i++)
        {
            int N = sc.nextInt();
            if (N <= 1 || (N % 2 == 0 && N != 2))
            {
                System.out.println("no");
            }
            else {
                int count = 0;
                for (int j = N - 1; j >= 2; j--)
                {
                    int Divisiblity = N % j;
                    if (Divisiblity == 0)
                    {
                        count++;
                    }
                }
                if (count == 0)
                {
                    System.out.println("yes");
                }
                else {
                    System.out.println("no");
                }
            }
        }
        sc.close();
    }
}