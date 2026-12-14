import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes her
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		for(int i = 1; i <= T; i++)
		{
		    int A = sc.nextInt();
		    int B = sc.nextInt();
		    int C = sc.nextInt();
		    int D = sc.nextInt();
		    
		    if (A - C < B - D)
		    {
		        System.out.println("First");
		    }
		    else if (A - C == B - D)
		    {
		        System.out.println("Any");
		    }
		    else{
		        System.out.println("Second");
		    }
		}
	}
}
