import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int T  = sc.nextInt();
		
		for (int i = 1; i <= T; i++)
		{
		    int X1 = sc.nextInt();
		    int Y1 = sc.nextInt();
		    int X2 = sc.nextInt();
		    int Y2 = sc.nextInt();
		    
		    if (X1 + Y1 < X2 + Y2)
		    {
		        System.out.println(X1 + Y1);
		    }
		    else{
		        System.out.println(X2 + Y2);
		    }
		}
	}
}
