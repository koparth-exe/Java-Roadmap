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
            int last_Digit = N % 10;
            while (N >= 10)
            {
                N /= 10;
            }
            System.out.println(last_Digit + N);
        }
	}
}
