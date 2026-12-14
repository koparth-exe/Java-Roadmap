# ONEMORE - Rating 319

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T17:37:14.825Z  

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
		int X = sc.nextInt();
		if (X < 3){
		    System.out.println("Gold");
		}
		else if(X >= 3 && X < 6)
		{
		    System.out.println("Silver");
		}
		else{
		    System.out.println("Bronze");
		}
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/ONEMORE)