# Perfect Number

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Easy |
| **Language** | java |
| **Solved On** | December 31, 2026 |
| **Link** | [View Problem](https://leetcode.com/problems/perfect-number/) |
| **Runtime** | 1 ms |
| **Memory** | 41.8 MB |

## Problem Description

<p>A <a href="https://en.wikipedia.org/wiki/Perfect_number" target="_blank"><strong>perfect number</strong></a> is a <strong>positive integer</strong> that is equal to the sum of its <strong>positive divisors</strong>, excluding the number itself. A <strong>divisor</strong> of an integer <code>x</code> is an integer that can divide <code>x</code> evenly.</p>

<p>Given an integer <code>n</code>, return <code>true</code><em> if </em><code>n</code><em> is a perfect number, otherwise return </em><code>false</code>.</p>

<p>&nbsp;</p>
<p><span class="float-right -my-0.5 ml-2 inline-flex select-none items-center" data-example-lang-controls=""><span role="group" class="inline-flex h-6 items-center rounded-sd-md bg-sd-muted p-0.5" data-example-lang-toggle=""><button type="button" aria-pressed="true" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-sd-border bg-sd-background text-sd-foreground">Original</button><button type="button" aria-pressed="false" class="h-5 max-w-[10rem] truncate whitespace-nowrap rounded-sd-sm border px-2 text-xs font-normal leading-none border-transparent text-sd-muted-foreground hover:text-sd-foreground">Java</button></span></span><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> num = 28
<strong>Output:</strong> true
<strong>Explanation:</strong> 28 = 1 + 2 + 4 + 7 + 14
1, 2, 4, 7, and 14 are all divisors of 28.
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> num = 7
<strong>Output:</strong> false
</pre>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= num &lt;= 10<sup>8</sup></code></li>
</ul>


##  Top Community Optimal Approach

<details>
<summary>Click to expand</summary>

**Title**: 👏Beats 95.58% of users with Java || ✅Simple & Easy Well Explained Solution using Factor Trick🔥💥
**Author**: [@Rutvik_Jasani](https://leetcode.com/Rutvik_Jasani/)
**Upvotes**: 12 👍
**Link**: [View Original Post](https://leetcode.com/problems/perfect-number/solutions/4977411/)

---

# Intuition
Get sum of all factors and remove num from factor and compare with num if it is similar then return true else false.

# I Think This Can Help You(For Proof Click on the Image)
[![Screenshot 2024-02-24 232407.png](https://assets.leetcode.com/users/images/19ae92a5-ba3e-45dd-83ba-d20d1cef4bcc_1712312186.0429928.png)](https://leetcode.com/problems/perfect-number/submissions/1223883952/)

# Approach
1. Initilize sum as 0, to store sum of all factors.
    ```
    int sum = 0;
    ```
2. Find the sum of all Factors.
    ```
    for(int i=1;i*i<num;i++){
        if(num%i==0){
            if(i!=(num/i)){
                sum = sum + i;
                sum = sum + (num/i);
            }else{
            sum = sum + i;
            }
        }
    }
    ```
3. Check if sum-num is equal to the num then return true else false.
    ```
    if((sum-num) == num){
        return true;
    }else{
        return false;
    }
    ```

# Complexity
- Time complexity:
O(root_n)

- Space complexity:
O(1)

# Code
```
class Solution {
    public boolean checkPerfectNumber(int num) {
        int sum = 0;
        for(int i=1;i*i<num;i++){
            if(num%i==0){
                if(i!=(num/i)){
                    sum = sum + i;
                    sum = sum + (num/i);
                }else{
                    sum = sum + i;
                }
            }
        }
        if((sum-num) == num){
            return true;
        }else{
            return false;
        }
    }
}
```

![_71eae110-0e71-4fc8-b986-1d9bcdd0a742.jpeg](https://assets.leetcode.com/users/images/445027fa-d456-4a61-98b4-ff1aeb03c604_1712312441.711216.jpeg)


</details>
