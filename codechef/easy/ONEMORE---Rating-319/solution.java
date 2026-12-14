import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int X = sc.nextInt();
		if (X < 3){
		    System.out.println("Gold");
		}
		else if(X >= 3 && X < 6)
		{
		    System.out.println("Silver");
		}
		else{
		    System.out.println("Bronze");
		}
	}
}
