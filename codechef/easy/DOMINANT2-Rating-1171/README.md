# DOMINANT2 - Rating 1171

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Dominant Element

You are given an array $A$ of length $N$. An element $X$ is said to be *dominant* if the frequency of $X$ in $A$ is strictly greater than the frequency of any other element in the $A$.

For example, if $A = [2, 1, 4, 4, 4]$ then $4$ is a dominant element since its frequency is higher than the frequency of any other element in $A$.

Find if there exists any dominant element in $A$.

### Input Format
- The first line of input contains a single integer $T$ — the number of test cases. Then the test cases follow.
- The first line of each test case contains an integer $N$ — the size of the array $A$.
- The second line of each test case contains $N$ space-separated integers $A_1, A_2, \ldots, A_N$ denoting the array $A$.
### Output Format

For each test case, output `YES` if there exists any dominant element in $A$. Otherwise, output `NO`.

You may print each character of `YES` and `NO` in uppercase or lowercase (for example, `yes`, `yEs`, `Yes` will be considered identical).

### Constraints
- $1 \le T \le 500$
- $1 \le N \le 1000$
- $1 \le A_i \le N$
### Sample 1:
Input
Output
```
4
5
2 2 2 2 2
4
1 2 3 4
4
3 3 2 1
6
1 1 2 2 3 4

```
```
YES
NO
YES
NO

```
### Explanation:

 **Test case $1$:** $2$ is the dominant element.

 **Test case $2$:** There does not exist any dominant element.

 **Test case $3$:** $3$ is the dominant element.

## Solution

**Language:** Java  
**Runtime:** 0.92 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T17:01:46.895Z  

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
```

---

[View on CodeChef](https://www.codechef.com/problems/DOMINANT2)