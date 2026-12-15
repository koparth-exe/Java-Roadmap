# BSSEA - Rating 850

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Best Seat

You are given an array $A$ of $N$ distinct integers, where $A_i$ represents the number of the $i$-th available seat in a cinema hall.

The  **center position**  is defined as the average of the smallest and largest values in $A$. This position may not be an integer and may not correspond to an available seat.

Find the  **available seat closest to the center position**. If two seats are equally close, choose the one with the  **smaller seat number**.

### Input Format
- The first line contains an integer $N$, the number of available seats.
- The second line contains $N$ distinct integers $A_1,A_2,\ldots,A_N$, in any order.
### Output Format

Print a single integer — the chosen seat number.

### Constraints
- $1 \le N \le 1000$
- $1 \le A_i \le 10^9$
- All seat numbers are distinct.
### Sample 1:
Input
Output

```
5
10 20 30 40 50
```

```
30
```

### Explanation:

The smallest and largest seat numbers are $10$ and $50$, so the center position is $(10+50)/2=30$.

Seat $30$ is available and lies exactly at the center.

### Sample 2:
Input
Output

```
6
1 2 3 7 8 9
```

```
3
```

### Explanation:

The center position is $(1+9)/2=5$.

Seats $3$ and $7$ are both $2$ units away from the center. Choose seat $3$ because its number is smaller.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T08:47:55.765Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] A = new int[N];

        int min = 0;
        int max = 0;

        for(int i = 0; i <= N - 1; i++)
        {
            A[i] = sc.nextInt();

            if (i == 0)
            {
                min = A[i];
                max = A[i];
            }

            if (A[i] > max)
            {
                max = A[i];
            }

            if (A[i] < min)
            {
                min = A[i];
            }
        }

        int centerSum = min + max;

        
        int min_diff = 2000000000;

        
        int answer = 0;

        for (int i = 0; i <= N - 1; i++)
        {
            
            int value = 2 * A[i];

            int diff;

            if (value > centerSum)
            {
                diff = value - centerSum;
            }
            else
            {
                diff = centerSum - value;
            }

            if (diff < min_diff)
            {
                min_diff = diff;
                answer = A[i];
            }

            else if (diff == min_diff && A[i] < answer)
            {
                answer = A[i];
            }
        }

        System.out.println(answer);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/BSSEA)