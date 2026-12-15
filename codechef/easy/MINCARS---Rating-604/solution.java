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
            int X = sc.nextInt();
            int[] A = new int[N];

            int Ev = 0;
            for (int j = 0; j <= N - 1; j++)
            {
                A[j] = sc.nextInt();
                if (A[j] >= X)
                {
                    Ev++;
                }
            }
            System.out.println(Ev);
        }
    }
}