# ACTEMP - Rating 580

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T04:54:13.563Z  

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
            int[] D = new int[N];
            
            int skip_problem = 0;
            for (int j = 0; j <= N - 1; j++)
            {
                D[j] = sc.nextInt();
                if (D[j] >= 1000)
                {
                    skip_problem++;
                }
            }
            System.out.println(skip_problem);
        }
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/ACTEMP)