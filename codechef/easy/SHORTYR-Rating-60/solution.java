import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
        Scanner sc = new Scanner(System.in);
        int Y = sc.nextInt();
        System.out.print((Y / 10) % 10);
        System.out.println(Y % 10);
	}
}
