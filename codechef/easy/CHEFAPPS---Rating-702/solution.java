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
            int S = sc.nextInt();
            int X = sc.nextInt();
            int Y = sc.nextInt();
            int Z = sc.nextInt();
            
            if (S >= X + Y + Z)
            {
                System.out.println(0);
            }
            else if (S - Y >= Z || S - X >= Z)
            {
                System.out.println(1);
            }
            else
            {
                System.out.println(2);
            }
        }
	}
}
