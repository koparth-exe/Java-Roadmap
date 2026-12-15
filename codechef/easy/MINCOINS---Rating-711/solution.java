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
        
        for(int i = 1; i <= T; i++)
        {
            int X = sc.nextInt();
            if(X % 5 != 0)
            {
                System.out.println(-1);
            }
            else{
                if(X % 10 == 5)
                {
                    System.out.println((X / 10) + 1);
                }
                else {
                    System.out.println(X / 10);
                }
            }
        }
	}
}
