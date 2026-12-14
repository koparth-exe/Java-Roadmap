# WATERFLOW - Rating 482

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T16:29:48.388Z  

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
            int R1 = sc.nextInt();
            int R2 = sc.nextInt();
            int R3 = sc.nextInt();
            
            if (R1 > R2 + R3)
            {
                System.out.println("Yes");
            }
            else if (R2 > R1 + R3)
            {
                System.out.println("Yes");
            }
            else if (R3 > R1 + R2)
            {
                System.out.println("Yes");
            }
            else {
                System.out.println("No");
            }

        }
	}
}
```

---

[View on CodeChef](https://www.codechef.com/problems/WATERFLOW)