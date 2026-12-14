import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int[] P = new int[4];
		int count = 0;
		for(int i = 0; i <= 3; i++)
		{
		    P[i] = sc.nextInt();
		    if (P[i] >= 10)
		    {
		        count++;
		    }
		}
		System.out.println(count);
	}
}
