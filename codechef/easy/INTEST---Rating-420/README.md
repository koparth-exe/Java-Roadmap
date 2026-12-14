# INTEST - Rating 420

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Enormous Input Test

You are given $N$ integers. Find the count of numbers divisible by $K$.

### Input Format

The input begins with two positive integers $N$, $K$. The next $N$ lines contains one positive integer each denoted by $A_i$.

### Output Format

Output a single number denoting how many integers are divisible by $K$.

### Constraints
- $1 \leq N, K \leq 10^7$
- $1 \leq A_i \leq 10^9$
### Sample 1:
Input
Output

```
7 3
1
51
966369
7
9
999996
11

```

```
4
```

### Explanation:

The integers divisible by $3$ are $51, 966369, 9,$ and $999996$. Thus, there are $4$ integers in total.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T15:32:52.861Z  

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
		int K = sc.nextInt();
		int[] A = new int[N];
		
		int count = 0;
		for (int i = 0; i <= N - 1; i++)
		{
		    A[i] = sc.nextInt();
		    if (A[i] % K == 0)
		    {
		        count++;
		    }
		}
		System.out.println(count);
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/INTEST)