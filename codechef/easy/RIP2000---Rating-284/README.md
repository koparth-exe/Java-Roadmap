# RIP2000 - Rating 284

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T17:25:33.405Z  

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
		
		int i = 1;
		while (i <= T)
		{
		    int X = sc.nextInt();
		    int Y = sc.nextInt();
		    
		    if (X > Y)
		    {
		        System.out.println(X);
		    }
		    else{
		        System.out.println(Y);
		    }
		    i++;
		}

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/RIP2000)