# OPMIN - Rating 928

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T08:37:46.188Z  

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t--> 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }
            // Your code goes here
            Arrays.sort(a);
            if (a[n - 2] != a[n - 1])
            {
                System.out.println(a[n - 2] + a[n - 1]);
            }
            else {
                for(int i = n - 1; i >= 0; i--)
                {
                    if (a[i] != a[i - 1])
                    {
                        System.out.println(a[i] + a[i - 1]);
                        break;
                    }
                }
            }
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/OPMIN)