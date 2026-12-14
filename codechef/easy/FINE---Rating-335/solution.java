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
		    
		    if (X <= 70)
		    {
		        System.out.println(0);
		    }
		    else if (X > 70 && X <= 100)
		    {
		        System.out.println(500);
		    }
		    else if (X > 100)
		    {
		        System.out.println(2000);
		    }
		}

	}
}
