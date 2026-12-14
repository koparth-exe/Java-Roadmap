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
            int C = sc.nextInt();
            
            if (C > 20)
            {
                System.out.println("Hot");
            }
            else{
                System.out.println("Cold");
            }
        }
	}
}
