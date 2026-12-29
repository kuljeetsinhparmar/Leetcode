# Invalid Tweets

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Easy |
| **Language** | mysql |
| **Solved On** | December 29, 2026 |
| **Link** | [View Problem](https://leetcode.com/problems/invalid-tweets/) |
| **Runtime** | 616 ms |
| **Memory** | 0B |

## Problem Description

<p>Table: <code>Tweets</code></p>

<pre>+----------------+---------+
| Column Name    | Type    |
+----------------+---------+
| tweet_id       | int     |
| content        | varchar |
+----------------+---------+
tweet_id is the primary key (column with unique values) for this table.
content consists of alphanumeric characters, '!', or ' ' and no other special characters.
This table contains all the tweets in a social media app.
</pre>

<p>&nbsp;</p>

<p>Write a solution to find the IDs of the invalid tweets. The tweet is invalid if the number of characters used in the content of the tweet is <strong>strictly greater</strong> than <code>15</code>.</p>

<p>Return the result table in <strong>any order</strong>.</p>

<p>The result format is in the following example.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> 
Tweets table:
+----------+-----------------------------------+
| tweet_id | content                           |
+----------+-----------------------------------+
| 1        | Let us Code                       |
| 2        | More than fifteen chars are here! |
+----------+-----------------------------------+
<strong>Output:</strong> 
+----------+
| tweet_id |
+----------+
| 2        |
+----------+
<strong>Explanation:</strong> 
Tweet 1 has length = 11. It is a valid tweet.
Tweet 2 has length = 33. It is an invalid tweet.
</pre>


##  Top Community Optimal Approach

<details>
<summary>Click to expand</summary>

**Title**: Solution With Extended Problem Statement
**Author**: [@Ahmed_Abdelmoneim](https://leetcode.com/Ahmed_Abdelmoneim/)
**Upvotes**: 264 👍
**Link**: [View Original Post](https://leetcode.com/problems/invalid-tweets/solutions/5350728/)

---

# Initial Problem Statement:
The task is to find the IDs of invalid tweets where the number of characters in the content exceeds 15.
# Solution
```
SELECT tweet_id FROM Tweets
WHERE LENGTH(content) > 15;
```
# Extended Problem Statement:
If the problem statement is modified such that a tweet is considered invalid if it contains more than 2 words, the following solution can be used:
# Modified Solution:
```
SELECT tweet_id
FROM Tweets
WHERE LENGTH(content) - LENGTH(REPLACE(content, \' \', \'\')) + 1 > 2;
```
- LENGTH(content): This returns the total length of the content
- REPLACE(content, \' \', \'\'): This removes all spaces from the content.
- LENGTH(content) - LENGTH(REPLACE(content, \' \', \'\')): This calculates the number of spaces in the content
- Adding 1 to the number of spaces gives the number of words.
- The condition LENGTH(content) - LENGTH(REPLACE(content, \' \', \'\')) + 1 > 2 checks if the number of words is greater than 2.

# Don\'t forget to upvote plz
![up vote catjpg.jpg](https://assets.leetcode.com/users/images/3f83fbcc-e239-4b5e-8ed4-3c5b5c6e47e3_1719041484.4801657.jpeg)



</details>
