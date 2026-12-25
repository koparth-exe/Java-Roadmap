# CFRTEST - Rating 1061

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Devu and friendship testing

Devu has **n** weird friends. Its his birthday today, so they thought that this is the best occasion for testing their friendship with him. They put up conditions before Devu that they will break the friendship unless he gives them a grand party on their chosen day. Formally, **i** th friend will break his friendship if he does not receive a grand party on **di** th day.

Devu despite being as rich as Gatsby, is quite frugal and can give at most one grand party daily. Also, he wants to invite only one person in a party. So he just wonders what is the maximum number of friendships he can save. Please help Devu in this tough task !!

### Input
- The first line of the input contains an integer **T** denoting the number of test cases. The description of **T** test cases follows.
- First line will contain a single integer denoting **n**.
- Second line will contain **n** space separated integers where **i** th integer corresponds to the day **di** th as given in the problem.
### Output

Print a single line corresponding to the answer of the problem.

### Constraints
- **1** ≤  **T** ≤  **104** 
- **1** ≤  **n** **≤ 50** 
- **1** ≤  **di** **≤ 100** 
### Sample 1:
Input
Output
```
2
2
3 2
2
1 1
```
```
2
1
```
### Explanation:

 **Example case 1.** Devu can give party to second friend on day 2 and first friend on day 3, so he can save both his friendships.

 **Example case 2.** Both the friends want a party on day 1, and as the Devu can not afford more than one party a day, so he can save only one of the friendships, so answer is 1.

## Solution

**Language:** Java  
**Runtime:** 0.88 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T16:50:46.082Z  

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
            int N = sc.nextInt();
            int [] D = new int[N];
            HashMap<Integer, Integer> numFreq = new HashMap<>();
            
            int saves = 0;
            for(int j = 0; j < N; j++)
            {
                D[j] = sc.nextInt();
                
                if(numFreq.containsKey(D[j]))
                {
                    numFreq.put(D[j], numFreq.get(D[j]) + 1);
                }
                else{
                    numFreq.put(D[j], 1);
                }
            }
            System.out.println(numFreq.size());
        }
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/CFRTEST)