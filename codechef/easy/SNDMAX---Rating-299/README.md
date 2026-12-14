# SNDMAX - Rating 299

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T17:32:36.823Z  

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
            int N = sc.nextInt();
            int X = sc.nextInt();
            
            if (N <= X)
            {
                System.out.println("Yes");
            }
            else{
                System.out.println("No");
            }
            i++;
        }
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/SNDMAX)