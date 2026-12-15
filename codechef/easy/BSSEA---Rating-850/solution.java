import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] A = new int[N];

        int min = 0;
        int max = 0;

        for(int i = 0; i <= N - 1; i++)
        {
            A[i] = sc.nextInt();

            if (i == 0)
            {
                min = A[i];
                max = A[i];
            }

            if (A[i] > max)
            {
                max = A[i];
            }

            if (A[i] < min)
            {
                min = A[i];
            }
        }

        int centerSum = min + max;

        
        int min_diff = 2000000000;

        
        int answer = 0;

        for (int i = 0; i <= N - 1; i++)
        {
            
            int value = 2 * A[i];

            int diff;

            if (value > centerSum)
            {
                diff = value - centerSum;
            }
            else
            {
                diff = centerSum - value;
            }

            if (diff < min_diff)
            {
                min_diff = diff;
                answer = A[i];
            }

            else if (diff == min_diff && A[i] < answer)
            {
                answer = A[i];
            }
        }

        System.out.println(answer);
    }
}