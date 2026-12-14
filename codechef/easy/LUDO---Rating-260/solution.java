import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes 
		Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        
        int i = 1;
        while (i <= T)
        {
            int X = sc.nextInt();
            if (X == 6)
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
