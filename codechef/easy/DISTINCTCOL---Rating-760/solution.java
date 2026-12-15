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
            int[] A = new int[N];
            int j;
            int max = 0;
            for (j = 0; j <= N - 1; j++)
            {
                A[j] = sc.nextInt();
                if (A[j] > max)
                {
                    max = A[j];
                }
            }
            System.out.println(max);
        }
        sc.close();
    }
}