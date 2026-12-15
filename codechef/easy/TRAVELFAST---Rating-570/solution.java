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
		    int X = sc.nextInt();
		    
		    if (X > N)
		    {
		        System.out.println(0);
		    }
		    else{
		        if ((N - X) % 4 == 0)
		        System.out.println((N - X) / 4);
		        else{
		            System.out.println(((N - X) / 4) + 1);
		        }
		    }
		}
	}
}
