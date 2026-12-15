# MAXTASTE - Rating 627

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Maximise the Tastiness

Chef is making a dish that consists of exactly two ingredients. He has four ingredients $A, B, C$ and $D$ with tastiness $a, b, c,$ and $d$ respectively. He can use either $A$ or $B$ as the first ingredient and either $C$ or $D$ as the second ingredient.

The tastiness of a dish is the sum of tastiness of its ingredients. Find the  **maximum**  possible tastiness of the dish that the chef can prepare.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- The first and only line of each test case contains four space-separated integers $a, b, c,$ and $d$ — the tastiness of the four ingredients.
### Output Format

For each test case, output on a new line the maximum possible tastiness of the dish that chef can prepare.

### Constraints
- $1 \leq T \leq 100$
- $1 \leq a, b, c, d \leq 100$
### Sample 1:
Input
Output

```
2
3 5 6 2
16 15 5 4

```

```
11
21
```

### Explanation:

 **Test case $1$:**  Chef can prepare a dish with ingredients $B$ and $C$ with a tastiness of $5+6=11$.

 **Test case $2$:**  Chef can prepare a dish with ingredients $A$ and $C$ with a tastiness of $16+5=21$.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T05:00:46.784Z  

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
            int D = sc.nextInt();
            
            int max;
            if(A >= B && C >= D)
            {
                System.out.println(A + C);
            }
            else if (A >= B && D >= C){
                System.out.println(A + D);
            }
            else if(B >= A && C >= D)
            {
                System.out.println(B + C);
            }
            else{
                System.out.println(B + D);
            }
        }
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/MAXTASTE)