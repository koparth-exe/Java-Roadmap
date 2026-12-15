import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main(String[] args) throws java.lang.Exception
    {
        // your code goes here
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int i = 1; i <= T; i++)
        {
            int N = sc.nextInt();
            String X = sc.next();
            char[] C = X.toCharArray();

            for (int j = 0; j <= N - 1; j++)
            {
                if (C[j] == 'A')
                {
                    System.out.print("T");
                }
                else if (C[j] == 'T')
                {
                    System.out.print("A");
                }
                else if (C[j] == 'C')
                {
                    System.out.print("G");
                }
                else if (C[j] == 'G')
                {
                    System.out.print("C");
                }
            }
            System.out.println();
        }
    }
}