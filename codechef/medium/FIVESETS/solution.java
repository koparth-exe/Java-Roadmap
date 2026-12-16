import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int S = sc.nextInt();
        
        if ((4 * N) < S)
        {
            int count = S - (4 * N);
            System.out.println(count);
        }
        else if ((4 * N) >= S) {
            System.out.println(0);
        }
	}
}