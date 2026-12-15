import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		int[] A = new int[N];
		
		for (int i = 0; i <= N - 1; i++)
		{
		    A[i] = sc.nextInt();
		}
		
		int M = sc.nextInt();
		int[] B = new int[M];

		for (int j = 0; j <= M - 1; j++)
		{
		    B[j] = sc.nextInt();
		}
		
		Arrays.sort(B);
		int i;
		boolean found = false;
		for (int j = 0; j <= M - 1; j++)
		{
		    if (j > 0 && B[j] == B[j - 1])
		    {
		        continue;
		    }
		    
		    int countA = 0;
		    int countB = 0;
		    
		    for (i = 0; i <= N - 1; i++)
		    {
		        if (A[i] == B[j])
		        {
		            countA++;
		        }
		    }
		    for (int k = 0; k <= M - 1; k++)
		    {
		        if (B[k] == B[j])
		        {
		            countB++;
		        }
		    }
		    if (countA < countB)
		    {
		        System.out.print(B[j] + " ");
		        found = true;
		    }
		}
		if (found == false)
		{
		    System.out.println(-1);
		}
	}
}
