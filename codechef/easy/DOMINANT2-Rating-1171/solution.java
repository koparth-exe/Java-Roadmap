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
        
        for (int i = 1; i <= T; i++)
        {
            int N = sc.nextInt();
            int [] A = new int [N];
            HashMap <Integer, Integer> freq = new HashMap<>();
            
            
            for (int j = 0; j < N; j++)
            {
                A[j] = sc.nextInt();
                if (freq.containsKey(A[j]))
                {
                    freq.put(A[j], freq.get(A[j]) + 1);
                }
                else {
                    freq.put(A[j], 1);
                }
            }
            int maxFreq = 0;
            for(int f : freq.keySet())
            {
                if (freq.get(f) > maxFreq)
                {
                    maxFreq = freq.get(f);
                }
            }
            int count = 0;
            for (int f : freq.keySet())
            {
                if (maxFreq == freq.get(f))
                {
                    count++;
                }
            }
            if (count == 1)
            {
                System.out.println("Yes");
            }
            else {
                System.out.println("No");
            }
        }
        sc.close();
	}
}