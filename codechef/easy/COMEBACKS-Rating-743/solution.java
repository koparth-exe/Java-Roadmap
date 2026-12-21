import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        
        for(int i = 1; i <= T; i++)
        {
            int N = sc.nextInt();
            int [] A = new int[N];
            
            HashSet <Integer> seen = new HashSet<>();
            int comeback = 0;
            for(int j = 0; j < N; j++)
            {
                A[j] = sc.nextInt();
                if (j >= 1 && A[j] != A[j - 1] && !seen.add(A[j]))
                {
                    comeback++;
                }
                seen.add(A[j]);
            }
            System.out.println(comeback);
        }
        sc.close();
	}
}