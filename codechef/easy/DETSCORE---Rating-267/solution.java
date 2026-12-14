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
        int i = 1;
        while (i <= T)
        {
            int X = sc.nextInt();
            int N = sc.nextInt();
            int score = (X * N) / 10;
            System.out.println(score);
            i++;
        }
    }
}