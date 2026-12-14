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
            N = N * 60;

            int time = 0;
            while (time < N)
            {
                time = time + 20;
            }
            System.out.println(time / 20);
        }

    }
}