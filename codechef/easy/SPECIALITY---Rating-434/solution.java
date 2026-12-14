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
		    int Z = sc.nextInt();
		    
		    if (X > Y && X > Z)
		    {
		        System.out.println("Setter");
		    }
		    else if (Y > X && Y > Z)
		    {
		        System.out.println("Tester");
		    }
		    else{
		        System.out.println("Editorialist");
		    }
		}
	}
}
