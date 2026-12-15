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
            int X = sc.nextInt();
            int Y = sc.nextInt();
            int R = sc.nextInt();

            int sticks = X + (R / 30);
            int j = 0;
            int Prod = 0;
            while (Prod < sticks)
            {
                Prod = Y * j;
                j++;
            }
            System.out.println(j - 1);
        }

    }
}