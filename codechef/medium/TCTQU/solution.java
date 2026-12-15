import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main(String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();

        int[] T = new int[N];

        for (int i = 0; i <= N - 1; i++)
        {
            T[i] = sc.nextInt();
        }
        long time = 0;

        for (int i = 0; i <= N - 1; i++)
        {
            if (i <= K)
            {
                if (T[i] < T[K])
                {
                    time = time + T[i];
                }
                else
                {
                    time = time + T[K];
                }
            }
            else
            {
                // People after K
                if (T[i] < T[K] - 1)
                {
                    time = time + T[i];
                }
                else
                {
                    time = time + T[K] - 1;
                }
            }
        }
        System.out.println(time);
    }
}