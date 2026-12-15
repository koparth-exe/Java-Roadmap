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
            int D = sc.nextInt();
            int L = sc.nextInt();
            int R = sc.nextInt();
            
            if (D >= L && D <= R)
            {
                System.out.println("Take second dose now");
            }
            else if (D > R)
            {
                System.out.println("Too Late");
            }
            else {
                System.out.println("Too Early");
            }
        }
	}
}
