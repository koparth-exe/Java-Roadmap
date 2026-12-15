# MISNUMM - Rating 850

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Missing Numbers

Chef has an original array $B$. After some elements are removed and the remaining elements are rearranged, it becomes array $A$.

Find all numbers whose  **frequency in $A$ is smaller than their frequency in $B$**. Print each such number  **once**, in increasing order.

It is possible that no elements were removed.

### Input Format
- The first line contains an integer $N$, the length of $A$.
- The second line contains $N$ space-separated integers $A_1,A_2,\ldots,A_N$.
- The third line contains an integer $M$, the length of $B$.
- The fourth line contains $M$ space-separated integers $B_1,B_2,\ldots,B_M$.
### Output Format

Print the missing numbers in increasing order, separated by spaces. If no numbers are missing, print $-1$.

### Constraints
- $1 \le N \le M \le 100$
- $1 \le A_i,B_i \le 10^4$
- $\max(B)-\min(B) \le 100$
- For every value, its frequency in $A$ does not exceed its frequency in $B$.
### Sample 1:
Input
Output

```
6
7 2 5 3 5 3
8
7 2 5 4 6 3 5 3
```

```
4 6
```

### Explanation:

Numbers $4$ and $6$ each occur once in $B$ and do not occur in $A$. Every other number has the same frequency in both arrays.

### Sample 2:
Input
Output

```
10
203 204 205 206 207 208 203 204 205 206
13
203 204 204 205 206 207 205 208 203 206 205 206 204
```

```
204 205 206
```

### Explanation:

Each of $204$, $205$, and $206$ occurs three times in $B$ but only twice in $A$. Each missing number is printed once.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T08:49:45.790Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		int[] A = new int[N];
		
		for (int i = 0; i <= N - 1; i++)
		{
		    A[i] = sc.nextInt();
		}
		
		int M = sc.nextInt();
		int[] B = new int[M];

		for (int j = 0; j <= M - 1; j++)
		{
		    B[j] = sc.nextInt();
		}
		
		Arrays.sort(B);
		int i;
		boolean found = false;
		for (int j = 0; j <= M - 1; j++)
		{
		    if (j > 0 && B[j] == B[j - 1])
		    {
		        continue;
		    }
		    
		    int countA = 0;
		    int countB = 0;
		    
		    for (i = 0; i <= N - 1; i++)
		    {
		        if (A[i] == B[j])
		        {
		            countA++;
		        }
		    }
		    for (int k = 0; k <= M - 1; k++)
		    {
		        if (B[k] == B[j])
		        {
		            countB++;
		        }
		    }
		    if (countA < countB)
		    {
		        System.out.print(B[j] + " ");
		        found = true;
		    }
		}
		if (found == false)
		{
		    System.out.println(-1);
		}
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/MISNUMM)