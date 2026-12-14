# DOREWARD - Rating 395

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T14:33:35.394Z  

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
            int Y = sc.nextInt();
            
            if (X * 5 >= Y)
            {
                System.out.println("Yes");
            }
            else{
                System.out.println("No");
            }
        }
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/DOREWARD)