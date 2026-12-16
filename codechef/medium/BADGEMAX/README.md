# BADGEMAX

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Anonymous Badges

There are $N$ people at a party, and person $i$ wears a badge with the integer $A_i$ written on it. A person is *anonymous* if at least one other person has the same integer written on their badge.

You may change the integer on **at most one** person's badge to any positive integer.

What is the maximum possible number of anonymous people?

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of two lines of input.
- The first line of each test case contains a single integer $N$ — the number of people.
- The second line contains $N$ space-separated integers $A_1, A_2, \ldots, A_N$ — the integers written on the badges.
### Output Format

For each test case, output on a new line the maximum possible number of anonymous people.

### Constraints
- $1 \leq T \leq 100$
- $2 \leq N \leq 100$
- $1 \leq A_i \leq N$
### Sample 1:
Input
Output
```
3
5
1 1 1 2 3
4
1 2 3 4
6
4 4 5 5 5 6

```
```
5
2
6

```
### Explanation:

 **Test case 1:** Change the $2$ to a $3$. All five people are now anonymous.

 **Test case 2:** Change the $4$ to a $1$. The two people with $1$ on their badges are now anonymous, and it can be shown that no single change does better.

 **Test case 3:** Change the $6$ to a $4$. All six people are now anonymous.

## Solution

**Language:** Java  
**Runtime:** 0.18 s  
**Memory:** N/A  
**Submitted:** 2026-12-16T16:47:57.194Z  

```java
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
```

---

[View on CodeChef](https://www.codechef.com/problems/BADGEMAX)