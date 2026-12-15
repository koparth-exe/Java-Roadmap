# MINPIZZA - Rating 541

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T04:49:25.045Z  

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
           int X = sc.nextInt();
           if (X > 100 && X <= 1000)
           {
               System.out.println(X - 25);
           }
           else if(X > 1000 && X <= 5000)
           {
               System.out.println(X - 100);
           }
           else if(X > 5000)
           {
               System.out.println(X - 500);
           }
           else{
               System.out.println(X);
           }
        }
	}
}
```

---

[View on CodeChef](https://www.codechef.com/problems/MINPIZZA)