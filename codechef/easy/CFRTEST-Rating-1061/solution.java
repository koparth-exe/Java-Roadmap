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
            int [] D = new int[N];
            HashMap<Integer, Integer> numFreq = new HashMap<>();
            
            int saves = 0;
            for(int j = 0; j < N; j++)
            {
                D[j] = sc.nextInt();
                
                if(numFreq.containsKey(D[j]))
                {
                    numFreq.put(D[j], numFreq.get(D[j]) + 1);
                }
                else{
                    numFreq.put(D[j], 1);
                }
            }
            System.out.println(numFreq.size());
        }
	}
}
