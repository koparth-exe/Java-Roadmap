# WAITTIME - Rating 316

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T17:36:42.825Z  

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
        int A = sc.nextInt();
        int B = sc.nextInt();
        int X = sc.nextInt();
        int Y = sc.nextInt();

        if (2 * A + B > 2 * X + Y)
        {
            System.out.println("Messi");
        }
        else if (2 * A + B < 2 * X + Y)
        {
            System.out.println("Ronaldo");
        }
        else {
            System.out.println("Equal");
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/WAITTIME)