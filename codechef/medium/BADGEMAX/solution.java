import java.util.*;

class Codechef
{
    public static void main(String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int i = 1; i <= T; i++)
        {
            int N = sc.nextInt();
            int[] A = new int[N];

            HashMap < Integer, Integer > same = new HashMap < > ();

            int ans = 0;
            int single = 0;

            for (int j = 0; j < N; j++)
            {
                A[j] = sc.nextInt();

                if (same.containsKey(A[j]))
                {
                    same.put(A[j], same.get(A[j]) + 1);
                }
                else
                {
                    same.put(A[j], 1);
                }
            }

            for (int key: same.keySet())
            {
                if (same.get(key) > 1)
                {
                    ans = ans + same.get(key);
                }
                else if (same.get(key) == 1)
                {
                    single++;
                }
            }

            if(single >= 2)
            {
                ans = ans + 2;
            }
            else if (single == 1)
            {
                ans = ans + 1;
            }

            System.out.println(ans);
        }
    }
}