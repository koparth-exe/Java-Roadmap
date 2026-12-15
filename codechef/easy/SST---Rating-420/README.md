# SST - Rating 420

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T04:57:12.563Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
        Scanner sc = new Scanner (System.in);
        int T = sc.nextInt();
        
        for (int i = 1; i <= T; i++)
        {
            int N = sc.nextInt();
            int Ld;
            int Rev = 0;
            while (N != 0)
            {
                Ld = N % 10;
                Rev = ((Rev * 10) + Ld);
                N = N / 10;
            }
            System.out.println(Rev);
        }
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/SST)