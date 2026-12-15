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
            int A = sc.nextInt();
            int B = sc.nextInt();
            int C = sc.nextInt();
            int D = sc.nextInt();
            
            int max;
            if(A >= B && C >= D)
            {
                System.out.println(A + C);
            }
            else if (A >= B && D >= C){
                System.out.println(A + D);
            }
            else if(B >= A && C >= D)
            {
                System.out.println(B + C);
            }
            else{
                System.out.println(B + D);
            }
        }
	}
}
