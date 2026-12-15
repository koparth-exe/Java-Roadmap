# FCTRL2 - Rating 646

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T07:48:18.539Z  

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
        
        for (int i = 1; i<= T; i++)
        {
            int N = sc.nextInt();
            int M = sc.nextInt();
            
            if (N <= M)
            {
                System.out.println(N);
            }
            else{
                System.out.println(N * 2 - M);
            }
            
        }
	}
}
```

---

[View on CodeChef](https://www.codechef.com/problems/FCTRL2)