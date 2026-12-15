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
            int[] heights = new int[N];
            for(int j = 0; j <= N - 1; j++)
            {
                heights[j] = sc.nextInt();
            }
            Arrays.sort(heights);
            System.out.println(heights[N - 1]);
        }
    }
}