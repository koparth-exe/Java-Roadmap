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
            int K = sc.nextInt();
            
            int Time = 0;
            if(N < K)
            {
                System.out.println(N);
            }
            else{
                for(int j = 1; j < N; j++)
                {
                    if(j % (K - 1) == 0)
                    {
                        Time = Time + 1;
                    }
                }
                System.out.println(Time + N);
            }
        }
	}
}
