# SALE - Rating 778

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Get Lowest Free

Chef goes to the supermarket to buy some items. Luckily there's a sale going on under which Chef gets the following offer:

- If Chef buys $3$ items then he gets the item (out of those $3$ items) having the lowest price as free.

For e.g. if Chef bought $3$ items with the cost $6$, $2$ and $4$, then he would get the item with cost $2$ as free. So he would only have to pay the cost of the other two items which will be $6 + 4 = 10$.

Chef buys $3$ items having prices $A$, $B$ and $C$ respectively. What is the amount of money Chef needs to pay?

### Input Format
- The first line will contain an integer $T$ - number of test cases. Then the test cases follow.
- The first and only line of each test case contains three integers $A, B, C$ - the prices of the items bought by Chef.
### Output Format

For each test case, output the price paid by Chef.

### Constraints
- $1 \leq T \leq 100$
- $1 \leq A, B, C \leq 10$
### Sample 1:
Input
Output

```
3
6 2 4
3 3 3
8 4 4

```

```
10
6
12

```

### Explanation:

 **Test case-1:**  Explained in the problem statement.

 **Test case-2:**  Since all the three items have the same price, Chef will get one of them free and will have to pay the cost of the other two items which will be $3 + 3 = 6$.

 **Test case-3:**  Chef will get one of the items having price $4$ as free and will have to pay the cost of the other two items which will be $8 + 4 = 12$.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T08:21:38.883Z  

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
            int A = sc.nextInt();
            int B = sc.nextInt();
            int C = sc.nextInt();
            
            if (A <= B && A <= C)
            {
                System.out.println(B + C);
            }
            else if (B <= C && B < A) {
                System.out.println(A + C);
            }
            else {
                System.out.println(A + B);
            }
        }
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/SALE)