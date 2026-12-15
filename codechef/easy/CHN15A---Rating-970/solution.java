import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int R = sc.nextInt();
		int O = sc.nextInt();
		int C = sc.nextInt();
		    
		if (R < (C + ((20 - O) * 6 * 6)))
		{
		    System.out.println("Yes");
		}
		else{
		    System.out.println("No");
		}
	}
}
