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
		    int A = sc.nextInt();
		    int B = sc.nextInt();
		    
		    int Gold = 0;
		    if (X != A && X != B)
		    {
		        Gold++;
		    }
		    if (Y != A && Y != B)
		    {
		        Gold++;
		    }
		    System.out.println(Gold);
		}
	}
}
