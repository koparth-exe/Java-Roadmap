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
            int Sum = 0;
            while(N != 0)
            {
                int Digit = N % 10;
                Sum += Digit;
                N = N / 10;
            }
            System.out.println(Sum);
        }
	}
}
