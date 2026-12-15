import java.util.*;
import java.lang.*;
import java.io.*;
import java.math.BigInteger;

class Codechef
{
    public static void main(String[] args) throws java.lang.Exception
    {
        // your code goes here
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        for (int i = 1; i <= T; i++)
        {
            int n = sc.nextInt();
            BigInteger facto = BigInteger.ONE;
            if (n == 0)
            {
                System.out.println(1);
            }
            else if(n == -1)
            {
                System.out.println(-1);
            }
            else {
                for (int j = 1; j <= n; j++)
                {
                    facto = facto.multiply(BigInteger.valueOf(j));
                }
                System.out.println(facto);
            }
        }
    }
}