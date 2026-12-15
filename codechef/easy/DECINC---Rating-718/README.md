# DECINC - Rating 718

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T07:51:39.702Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main(String[] args) throws java.lang.Exception
    {
        // your code goes here
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int i = 1; i <= T; i++)
        {
            float A = sc.nextInt();
            float X = sc.nextInt();
            float B = sc.nextInt();
            float Y = sc.nextInt();

            if (A / X > B / Y)
            {
                System.out.println("Alice");
            }
            else if (A / X == B / Y)
            {
                System.out.println("Equal");
            }
            else {
                System.out.println("Bob");
            }
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/DECINC)