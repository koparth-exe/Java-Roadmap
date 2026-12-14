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
		int K = sc.nextInt();
		int[] A = new int[N];
		
		int count = 0;
		for (int i = 0; i <= N - 1; i++)
		{
		    A[i] = sc.nextInt();
		    if (A[i] % K == 0)
		    {
		        count++;
		    }
		}
		System.out.println(count);
	}
}
