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
            int A = sc.nextInt();
            int B = sc.nextInt();
            
            int rounds = (int)(Math.log(N) / Math.log(2));
            
            int time = 0;
            for (int j = 1; j <= rounds; j++)
            {
                time = time + A;
                if(j <  rounds)
                {
                    time = time + B;
                }
            }
            System.out.println(time);
        }
        sc.close();
	}
}