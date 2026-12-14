# INTRDSGN - Rating 373

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Interior Design

Chef decided to redecorate his house, and now needs to decide between two different styles of interior design.

For the first style, tiling the floor will cost $X_1$ rupees and painting the walls will cost $Y_1$ rupees.

For the second style, tiling the floor will cost $X_2$ rupees and painting the walls will cost $Y_2$ rupees.

Chef will choose whichever style has the lower total cost. How much will Chef pay for his interior design?

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of a single line of input, containing $4$ space-separated integers $X_1, Y_1, X_2, Y_2$ as described in the statement.
### Output Format

For each test case, output on a new line the amount Chef will pay for interior design.

### Constraints
- $1 \leq T \leq 100$
- $1 \leq X_1, Y_1, X_2, Y_2 \leq 100$
### Sample 1:
Input
Output

```
4
10 20 9 25
10 20 9 20
10 20 20 10
100 43 85 61

```

```
30
29
30
143
```

### Explanation:

 **Test case $1$:**  The first style costs $10 + 20 = 30$ rupees, and the second costs $9 + 25 = 34$ rupees. The first is cheaper, so Chef will pay $30$ rupees.

 **Test case $2$:**  The first style costs $10 + 20 = 30$ rupees, and the second costs $9 + 20 = 29$ rupees. The second is cheaper, so Chef will pay $29$ rupees.

 **Test case $3$:**  The first style costs $10 + 20 = 30$ rupees, and the second costs $20 + 10 = 30$ rupees. Both styles cost the same, so Chef is always going to pay $30$ rupees.

 **Test case $4$:**  The first style costs $100 + 43 = 143$ rupees, and the second costs $85 + 61 = 146$ rupees. The first is cheaper, so Chef will pay $143$ rupees.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T17:46:26.539Z  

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
		int T  = sc.nextInt();
		
		for (int i = 1; i <= T; i++)
		{
		    int X1 = sc.nextInt();
		    int Y1 = sc.nextInt();
		    int X2 = sc.nextInt();
		    int Y2 = sc.nextInt();
		    
		    if (X1 + Y1 < X2 + Y2)
		    {
		        System.out.println(X1 + Y1);
		    }
		    else{
		        System.out.println(X2 + Y2);
		    }
		}
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/INTRDSGN)