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
            String S = sc.next();
            
            char [] letter = S.toCharArray();
            
            int cons_count = 0;
            for(int j = 0; j < N; j++)
            {
                if(letter[j] == 'a' || letter[j] == 'e' || letter[j] == 'i' || letter[j] == 'o' || letter[j] == 'u')
                {
                    cons_count = 0;
                }
                else{
                    cons_count++;
                    if(cons_count == 4)
                    {
                        System.out.println("No");
                        break;
                    }
                }
            }
            if (cons_count < 4)
            {
                System.out.println("Yes");
            }
        }
	}
}