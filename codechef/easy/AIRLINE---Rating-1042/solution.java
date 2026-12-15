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
		
		int i = 1;
		while (i <= T)
		{
		    int A = sc.nextInt();
		    int B = sc.nextInt();
		    int C = sc.nextInt();
		    int D = sc.nextInt();
		    int E = sc.nextInt();
		    
	        if (A + B <= D && C <= E || A + C <= D && B <= E || B + C <= D && A <= E)
	        {
	            System.out.println("Yes");
	        }
	        else{
	            System.out.println("No");
	        }
	        i++;
		}
	}
}
