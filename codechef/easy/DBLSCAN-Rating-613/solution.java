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
        
        for (int i = 1; i <= T; i++)
        {
            int N = sc.nextInt();
            int X = sc.nextInt();
            int [] A = new int[N];
            
            int total = 0;
            for (int j = 0; j < N; j++)
            {
                A[j] = sc.nextInt();
                total += A[j];
            }
            int count = 0;
            for (int j = 0; j < N; j++)
            {
                if(A[j] == X - total)
                {
                    count++;
                }
            }
            if(count == 1)
            {
                System.out.println("Yes");
            }
            else{
                System.out.println("No");
            }
        }
        sc.close();
	}
}
