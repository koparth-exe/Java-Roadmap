# CREDCOINS - Rating 720

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T04:48:45.045Z  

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
        int N = sc.nextInt();
        int[] A = new int[N];

        int count_even = 0;
        int count_odd = 0;
        for (int i = 0; i <= N - 1; i++)
        {
            A[i] = sc.nextInt();
            if (A[i] % 2 == 0)
            {
                count_even++;
            }
            else {
                count_odd++;
            }
        }
        if (count_even > count_odd)
        {
            System.out.println("Ready for battle");
        }
        else {
            System.out.println("Not Ready");
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/CREDCOINS)