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
		    int X = sc.nextInt();
		    int Y = sc.nextInt();
		    
		    if (3 * X < 2 * Y)
		    {
		        System.out.println(3 * X);
		    }
		    else
		    {
		        System.out.println(2 * Y);
		    }
		}

	}
}
