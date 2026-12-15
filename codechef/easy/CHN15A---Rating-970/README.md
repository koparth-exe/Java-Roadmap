# CHN15A - Rating 970

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T08:20:45.694Z  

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
		int R = sc.nextInt();
		int O = sc.nextInt();
		int C = sc.nextInt();
		    
		if (R < (C + ((20 - O) * 6 * 6)))
		{
		    System.out.println("Yes");
		}
		else{
		    System.out.println("No");
		}
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/CHN15A)