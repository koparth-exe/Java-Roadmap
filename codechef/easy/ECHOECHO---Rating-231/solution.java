import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main(String[] args) throws java.lang.Exception
    {
        // your code goes here
        Scanner sc = new Scanner(System.in);
        String S = sc.next();
        char[] C = S.toCharArray();

        if (C[0] == C[2] && C[1] == C[3])
        {
            System.out.println("Yes");
        }
        else {
            System.out.println("No");
        }
    }
}