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
        
        
        for (int i =1; i <= T; i++)
        {
            int set[] = new int[3];
            int max1, max2 = 0;
            for (int j = 0; j <= 2; j++)
            {
                set[j] = sc.nextInt();
            }
            Arrays.sort(set);
            System.out.println(set[1]);
        }
	}
}
