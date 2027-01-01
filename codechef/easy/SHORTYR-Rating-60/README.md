# SHORTYR - Rating 60

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Short Year

When writing a year in documents, often only its last two digits are written.

Given a year $Y$, write its short form — that is, the last two digits of $Y$.

### Input Format
- The first and only line of input will contain a single integer $Y$ — the year.
### Output Format

Output a single integer: the short form of the year $Y$ (its last two digits).

### Constraints
- $2010 \leq Y \leq 2099$
### Sample 1:
Input
Output
```
2026
```
```
26
```
### Explanation:

The last two digits of $2026$ are $26$.

### Sample 2:
Input
Output
```
2010
```
```
10
```
### Explanation:

The last two digits of $2010$ are $10$.

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2027-01-01T13:54:36.023Z  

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
        int Y = sc.nextInt();
        System.out.print((Y / 10) % 10);
        System.out.println(Y % 10);
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/SHORTYR)