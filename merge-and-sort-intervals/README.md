
# **Merge and Sort Intervals**

## **Problem**

**Given a list of intervals, merge all overlapping intervals and return the resulting list of non-overlapping intervals sorted by their start times.**

## **Approach**

**Sorting + Greedy Approach**

1. Create an empty list called `result` to store the merged intervals.
2. Check whether the input is null or empty. If so, return the empty result.
3. Sort the intervals based on their starting times using a comparator.
4. Initialize `start` and `end` with the first interval.
5. Traverse the remaining intervals:
   - If the current interval overlaps with the previous interval (`currentStart <= end`), update `end` using `Math.max()`.
   - Otherwise, add the previous merged interval to the result and initialize a new interval.
6. Add the last merged interval to the result.
7. Return the result.

## **Example 1**

**Input:**

intervals = [[1,3],[2,6],[8,10],[15,18]]

**Output:**

[[1,6],[8,10],[15,18]]

**Explanation:**

The intervals [1,3] and [2,6] overlap, so they are merged into [1,6]. The remaining intervals do not overlap.

## **Example 2**

**Input:**

intervals = [[1,4],[4,5]]

**Output:**

[[1,5]]

**Explanation:**

The intervals overlap at the endpoint 4, so they are merged into [1,5].

## **Complexity**

**Time Complexity:** O(n log n), due to sorting the intervals. The traversal takes O(n).

**Space Complexity:** O(n), for storing the merged intervals in the result list.

## **Topics**

- Array
- Sorting
- Greedy
- Intervals

## **Platform**

HackerRank

**Problem Link:** https://www.hackerrank.com/contests/software-engineer-prep-kit/challenges/merge-and-sort-intervals/problem
