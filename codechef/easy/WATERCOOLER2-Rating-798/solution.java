import java.util.*;
import java.lang.*;
import java.io.*;
import java.math.BigInteger;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        
        for (int i = 1; i <= T; i++)
        {
            BigInteger X = sc.nextBigInteger();
            BigInteger Y = sc.nextBigInteger();
            
            BigInteger result = Y.subtract(BigInteger.ONE).divide(X);
            System.out.println(result);
        }
	}
}
