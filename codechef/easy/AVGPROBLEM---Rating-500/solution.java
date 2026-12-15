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
            float A = sc.nextInt();
            float B = sc.nextInt();
            int C = sc.nextInt();
            
            if ((A + B) / 2 > C)
            {
                System.out.println("Yes");
            }
            else{
                System.out.println("No");
            }
        }
	}
}
