# dsa-leetcode-practice
LeetCode problem solutions organized by topic such as arrays, strings, trees, graphs, dynamic programming, and more.
# DSA LeetCode Practice

This repository contains my solutions to various **LeetCode problems** implemented in **C++**.
The goal of this repository is to improve my **problem-solving skills**, strengthen my understanding of **Data Structures and Algorithms**, and prepare for **technical interviews**.

---

## 📌 Language

* C++
* Java
---

## 📂 Folder Structure

Problems are organized by topic:

```
dsa-leetcode-practice
│
├── arrays
├── strings
├── linked-list
├── stack
├── queue
├── trees
├── graphs
├── dynamic-programming
└── miscellaneous
```

Each folder contains solutions to problems related to that topic.

---

## 🎯 Goals

* Solve LeetCode problems consistently
* Improve algorithmic thinking
* Learn optimized approaches
* Prepare for coding interviews

---

## 🚀 Topics Covered

* Arrays
* Strings
* Linked Lists
* Stacks & Queues
* Trees
* Graphs
* Recursion
* Dynamic Programming
* Greedy Algorithms
* Sliding Window
* Binary Search

---

## 📖 Problem Format

Each solution file typically contains:

* Problem name
* Problem link
* Approach used
* Time Complexity
* Space Complexity
* C++ implementation

---

## 💡 Example

```cpp
// Problem: Two Sum
// Link:

class Solution {
public:
    vector<int> twoSum(vector<int>& nums, int target) {
        unordered_map<int,int> mp;
        
        for(int i=0;i<nums.size();i++){
            int complement = target - nums[i];
            
            if(mp.count(complement)){
                return {mp[complement], i};
            }
            
            mp[nums[i]] = i;
        }
        
        return {};
    }
};
```

---

## ⭐ Progress

I will keep updating this repository as I solve more problems.

---

## 📚 Platform

Problems are taken from **LeetCode**.

---

## 🔗 Author
**Mohd Dilshan**

Maintained by me as part of my **DSA learning journey**.

<!---LeetCode Topics Start-->
# LeetCode Topics
## Math
|  |
| ------- |
| [0069-sqrtx](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0069-sqrtx) |
| [0070-climbing-stairs](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0070-climbing-stairs) |
| [0089-gray-code](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0089-gray-code) |
| [0231-power-of-two](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0231-power-of-two) |
| [0258-add-digits](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0258-add-digits) |
| [0319-bulb-switcher](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0319-bulb-switcher) |
| [0326-power-of-three](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0326-power-of-three) |
| [0342-power-of-four](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0342-power-of-four) |
| [0367-valid-perfect-square](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0367-valid-perfect-square) |
| [0672-bulb-switcher-ii](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0672-bulb-switcher-ii) |
| [1201-ugly-number-iii](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1201-ugly-number-iii) |
| [1281-subtract-the-product-and-sum-of-digits-of-an-integer](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1281-subtract-the-product-and-sum-of-digits-of-an-integer) |
| [1295-find-numbers-with-even-number-of-digits](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1295-find-numbers-with-even-number-of-digits) |
| [1352-product-of-the-last-k-numbers](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1352-product-of-the-last-k-numbers) |
| [1432-max-difference-you-can-get-from-changing-an-integer](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1432-max-difference-you-can-get-from-changing-an-integer) |
| [1524-number-of-sub-arrays-with-odd-sum](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1524-number-of-sub-arrays-with-odd-sum) |
| [2235-add-two-integers](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2235-add-two-integers) |
| [2843-count-symmetric-integers](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2843-count-symmetric-integers) |
| [3360-stone-removal-game](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3360-stone-removal-game) |
| [3411-maximum-subarray-with-equal-products](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3411-maximum-subarray-with-equal-products) |
| [3732-maximum-product-of-three-elements-after-one-replacement](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3732-maximum-product-of-three-elements-after-one-replacement) |
| [3789-minimum-cost-to-acquire-required-items](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3789-minimum-cost-to-acquire-required-items) |
| [3875-construct-uniform-parity-array-i](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3875-construct-uniform-parity-array-i) |
| [3894-traffic-signal-color](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3894-traffic-signal-color) |
## Bit Manipulation
|  |
| ------- |
| [0089-gray-code](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0089-gray-code) |
| [0136-single-number](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0136-single-number) |
| [0231-power-of-two](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0231-power-of-two) |
| [0342-power-of-four](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0342-power-of-four) |
| [0389-find-the-difference](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0389-find-the-difference) |
| [0672-bulb-switcher-ii](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0672-bulb-switcher-ii) |
| [0832-flipping-an-image](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0832-flipping-an-image) |
| [3530-maximum-profit-from-valid-topological-order-in-dag](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3530-maximum-profit-from-valid-topological-order-in-dag) |
## Recursion
|  |
| ------- |
| [0021-merge-two-sorted-lists](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0021-merge-two-sorted-lists) |
| [0206-reverse-linked-list](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0206-reverse-linked-list) |
| [0231-power-of-two](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0231-power-of-two) |
| [0326-power-of-three](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0326-power-of-three) |
| [0342-power-of-four](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0342-power-of-four) |
## Array
|  |
| ------- |
| [0001-two-sum](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0001-two-sum) |
| [0026-remove-duplicates-from-sorted-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0026-remove-duplicates-from-sorted-array) |
| [0027-remove-element](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0027-remove-element) |
| [0033-search-in-rotated-sorted-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0033-search-in-rotated-sorted-array) |
| [0034-find-first-and-last-position-of-element-in-sorted-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0034-find-first-and-last-position-of-element-in-sorted-array) |
| [0035-search-insert-position](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0035-search-insert-position) |
| [0051-n-queens](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0051-n-queens) |
| [0053-maximum-subarray](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0053-maximum-subarray) |
| [0075-sort-colors](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0075-sort-colors) |
| [0088-merge-sorted-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0088-merge-sorted-array) |
| [0136-single-number](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0136-single-number) |
| [0153-find-minimum-in-rotated-sorted-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0153-find-minimum-in-rotated-sorted-array) |
| [0162-find-peak-element](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0162-find-peak-element) |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0167-two-sum-ii-input-array-is-sorted) |
| [0169-majority-element](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0169-majority-element) |
| [0215-kth-largest-element-in-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0215-kth-largest-element-in-an-array) |
| [0283-move-zeroes](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0283-move-zeroes) |
| [0410-split-array-largest-sum](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0410-split-array-largest-sum) |
| [0414-third-maximum-number](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0414-third-maximum-number) |
| [0485-max-consecutive-ones](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0485-max-consecutive-ones) |
| [0560-subarray-sum-equals-k](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0560-subarray-sum-equals-k) |
| [0704-binary-search](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0704-binary-search) |
| [0705-design-hashset](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0705-design-hashset) |
| [0744-find-smallest-letter-greater-than-target](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0744-find-smallest-letter-greater-than-target) |
| [0747-largest-number-at-least-twice-of-others](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0747-largest-number-at-least-twice-of-others) |
| [0832-flipping-an-image](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0832-flipping-an-image) |
| [0852-peak-index-in-a-mountain-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0852-peak-index-in-a-mountain-array) |
| [0867-transpose-matrix](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0867-transpose-matrix) |
| [0907-sum-of-subarray-minimums](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0907-sum-of-subarray-minimums) |
| [0912-sort-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0912-sort-an-array) |
| [0977-squares-of-a-sorted-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0977-squares-of-a-sorted-array) |
| [1202-smallest-string-with-swaps](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1202-smallest-string-with-swaps) |
| [1267-count-servers-that-communicate](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1267-count-servers-that-communicate) |
| [1295-find-numbers-with-even-number-of-digits](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1295-find-numbers-with-even-number-of-digits) |
| [1352-product-of-the-last-k-numbers](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1352-product-of-the-last-k-numbers) |
| [1357-apply-discount-every-n-orders](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1357-apply-discount-every-n-orders) |
| [1385-find-the-distance-value-between-two-arrays](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1385-find-the-distance-value-between-two-arrays) |
| [1524-number-of-sub-arrays-with-odd-sum](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1524-number-of-sub-arrays-with-odd-sum) |
| [1572-matrix-diagonal-sum](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1572-matrix-diagonal-sum) |
| [1606-find-servers-that-handled-most-number-of-requests](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1606-find-servers-that-handled-most-number-of-requests) |
| [1882-process-tasks-using-servers](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1882-process-tasks-using-servers) |
| [1961-check-if-string-is-a-prefix-of-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1961-check-if-string-is-a-prefix-of-array) |
| [1992-find-all-groups-of-farmland](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1992-find-all-groups-of-farmland) |
| [2053-kth-distinct-string-in-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2053-kth-distinct-string-in-an-array) |
| [2088-count-fertile-pyramids-in-a-land](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2088-count-fertile-pyramids-in-a-land) |
| [2097-valid-arrangement-of-pairs](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2097-valid-arrangement-of-pairs) |
| [2104-sum-of-subarray-ranges](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2104-sum-of-subarray-ranges) |
| [2256-minimum-average-difference](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2256-minimum-average-difference) |
| [2295-replace-elements-in-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2295-replace-elements-in-an-array) |
| [2567-minimum-score-by-changing-two-elements](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2567-minimum-score-by-changing-two-elements) |
| [2913-subarrays-distinct-element-sum-of-squares-i](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2913-subarrays-distinct-element-sum-of-squares-i) |
| [3041-maximize-consecutive-elements-in-an-array-after-modification](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3041-maximize-consecutive-elements-in-an-array-after-modification) |
| [3105-longest-strictly-increasing-or-strictly-decreasing-subarray](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3105-longest-strictly-increasing-or-strictly-decreasing-subarray) |
| [3331-find-subtree-sizes-after-changes](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3331-find-subtree-sizes-after-changes) |
| [3364-minimum-positive-sum-subarray](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3364-minimum-positive-sum-subarray) |
| [3411-maximum-subarray-with-equal-products](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3411-maximum-subarray-with-equal-products) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
| [3500-minimum-cost-to-divide-array-into-subarrays](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3500-minimum-cost-to-divide-array-into-subarrays) |
| [3530-maximum-profit-from-valid-topological-order-in-dag](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3530-maximum-profit-from-valid-topological-order-in-dag) |
| [3693-climbing-stairs-ii](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3693-climbing-stairs-ii) |
| [3732-maximum-product-of-three-elements-after-one-replacement](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3732-maximum-product-of-three-elements-after-one-replacement) |
| [3738-longest-non-decreasing-subarray-after-replacing-at-most-one-element](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3738-longest-non-decreasing-subarray-after-replacing-at-most-one-element) |
| [3842-toggle-light-bulbs](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3842-toggle-light-bulbs) |
| [3875-construct-uniform-parity-array-i](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3875-construct-uniform-parity-array-i) |
| [3946-maximum-number-of-items-from-sale-i](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3946-maximum-number-of-items-from-sale-i) |
| [3947-maximum-number-of-items-from-sale-ii](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3947-maximum-number-of-items-from-sale-ii) |
| [3964-minimum-lights-to-illuminate-a-road](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3964-minimum-lights-to-illuminate-a-road) |
## Sorting
|  |
| ------- |
| [0075-sort-colors](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0075-sort-colors) |
| [0088-merge-sorted-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0088-merge-sorted-array) |
| [0169-majority-element](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0169-majority-element) |
| [0215-kth-largest-element-in-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0215-kth-largest-element-in-an-array) |
| [0242-valid-anagram](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0242-valid-anagram) |
| [0389-find-the-difference](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0389-find-the-difference) |
| [0414-third-maximum-number](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0414-third-maximum-number) |
| [0747-largest-number-at-least-twice-of-others](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0747-largest-number-at-least-twice-of-others) |
| [0912-sort-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0912-sort-an-array) |
| [0977-squares-of-a-sorted-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0977-squares-of-a-sorted-array) |
| [1202-smallest-string-with-swaps](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1202-smallest-string-with-swaps) |
| [1385-find-the-distance-value-between-two-arrays](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1385-find-the-distance-value-between-two-arrays) |
| [2567-minimum-score-by-changing-two-elements](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2567-minimum-score-by-changing-two-elements) |
| [3041-maximize-consecutive-elements-in-an-array-after-modification](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3041-maximize-consecutive-elements-in-an-array-after-modification) |
| [3545-minimum-deletions-for-at-most-k-distinct-characters](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3545-minimum-deletions-for-at-most-k-distinct-characters) |
| [3732-maximum-product-of-three-elements-after-one-replacement](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3732-maximum-product-of-three-elements-after-one-replacement) |
| [3842-toggle-light-bulbs](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3842-toggle-light-bulbs) |
| [3947-maximum-number-of-items-from-sale-ii](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3947-maximum-number-of-items-from-sale-ii) |
## Backtracking
|  |
| ------- |
| [0051-n-queens](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0051-n-queens) |
| [0077-combinations](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0077-combinations) |
| [0089-gray-code](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0089-gray-code) |
## Divide and Conquer
|  |
| ------- |
| [0053-maximum-subarray](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0053-maximum-subarray) |
| [0169-majority-element](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0169-majority-element) |
| [0215-kth-largest-element-in-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0215-kth-largest-element-in-an-array) |
| [0912-sort-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0912-sort-an-array) |
## Dynamic Programming
|  |
| ------- |
| [0053-maximum-subarray](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0053-maximum-subarray) |
| [0070-climbing-stairs](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0070-climbing-stairs) |
| [0410-split-array-largest-sum](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0410-split-array-largest-sum) |
| [0907-sum-of-subarray-minimums](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0907-sum-of-subarray-minimums) |
| [1524-number-of-sub-arrays-with-odd-sum](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1524-number-of-sub-arrays-with-odd-sum) |
| [2060-check-if-an-original-string-exists-given-two-encoded-strings](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2060-check-if-an-original-string-exists-given-two-encoded-strings) |
| [2086-minimum-number-of-food-buckets-to-feed-the-hamsters](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2086-minimum-number-of-food-buckets-to-feed-the-hamsters) |
| [2088-count-fertile-pyramids-in-a-land](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2088-count-fertile-pyramids-in-a-land) |
| [2262-total-appeal-of-a-string](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2262-total-appeal-of-a-string) |
| [2911-minimum-changes-to-make-k-semi-palindromes](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2911-minimum-changes-to-make-k-semi-palindromes) |
| [3041-maximize-consecutive-elements-in-an-array-after-modification](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3041-maximize-consecutive-elements-in-an-array-after-modification) |
| [3500-minimum-cost-to-divide-array-into-subarrays](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3500-minimum-cost-to-divide-array-into-subarrays) |
| [3530-maximum-profit-from-valid-topological-order-in-dag](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3530-maximum-profit-from-valid-topological-order-in-dag) |
| [3693-climbing-stairs-ii](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3693-climbing-stairs-ii) |
| [3738-longest-non-decreasing-subarray-after-replacing-at-most-one-element](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3738-longest-non-decreasing-subarray-after-replacing-at-most-one-element) |
| [3946-maximum-number-of-items-from-sale-i](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3946-maximum-number-of-items-from-sale-i) |
## Simulation
|  |
| ------- |
| [0258-add-digits](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0258-add-digits) |
| [0832-flipping-an-image](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0832-flipping-an-image) |
| [0867-transpose-matrix](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0867-transpose-matrix) |
| [1606-find-servers-that-handled-most-number-of-requests](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1606-find-servers-that-handled-most-number-of-requests) |
| [2243-calculate-digit-sum-of-a-string](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2243-calculate-digit-sum-of-a-string) |
| [2295-replace-elements-in-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2295-replace-elements-in-an-array) |
| [3360-stone-removal-game](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3360-stone-removal-game) |
| [3561-resulting-string-after-adjacent-removals](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3561-resulting-string-after-adjacent-removals) |
| [3842-toggle-light-bulbs](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3842-toggle-light-bulbs) |
| [3894-traffic-signal-color](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3894-traffic-signal-color) |
## Number Theory
|  |
| ------- |
| [0258-add-digits](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0258-add-digits) |
| [1201-ugly-number-iii](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1201-ugly-number-iii) |
| [3411-maximum-subarray-with-equal-products](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3411-maximum-subarray-with-equal-products) |
## Greedy
|  |
| ------- |
| [0410-split-array-largest-sum](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0410-split-array-largest-sum) |
| [1432-max-difference-you-can-get-from-changing-an-integer](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1432-max-difference-you-can-get-from-changing-an-integer) |
| [2086-minimum-number-of-food-buckets-to-feed-the-hamsters](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2086-minimum-number-of-food-buckets-to-feed-the-hamsters) |
| [2567-minimum-score-by-changing-two-elements](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2567-minimum-score-by-changing-two-elements) |
| [3545-minimum-deletions-for-at-most-k-distinct-characters](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3545-minimum-deletions-for-at-most-k-distinct-characters) |
| [3732-maximum-product-of-three-elements-after-one-replacement](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3732-maximum-product-of-three-elements-after-one-replacement) |
| [3789-minimum-cost-to-acquire-required-items](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3789-minimum-cost-to-acquire-required-items) |
| [3946-maximum-number-of-items-from-sale-i](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3946-maximum-number-of-items-from-sale-i) |
| [3947-maximum-number-of-items-from-sale-ii](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3947-maximum-number-of-items-from-sale-ii) |
## Enumeration
|  |
| ------- |
| [2843-count-symmetric-integers](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2843-count-symmetric-integers) |
| [3411-maximum-subarray-with-equal-products](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3411-maximum-subarray-with-equal-products) |
## String
|  |
| ------- |
| [0008-string-to-integer-atoi](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0008-string-to-integer-atoi) |
| [0125-valid-palindrome](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0125-valid-palindrome) |
| [0242-valid-anagram](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0242-valid-anagram) |
| [0344-reverse-string](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0344-reverse-string) |
| [0383-ransom-note](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0383-ransom-note) |
| [0387-first-unique-character-in-a-string](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0387-first-unique-character-in-a-string) |
| [0389-find-the-difference](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0389-find-the-difference) |
| [1047-remove-all-adjacent-duplicates-in-string](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1047-remove-all-adjacent-duplicates-in-string) |
| [1202-smallest-string-with-swaps](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1202-smallest-string-with-swaps) |
| [1796-second-largest-digit-in-a-string](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1796-second-largest-digit-in-a-string) |
| [1844-replace-all-digits-with-characters](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1844-replace-all-digits-with-characters) |
| [1961-check-if-string-is-a-prefix-of-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1961-check-if-string-is-a-prefix-of-array) |
| [2053-kth-distinct-string-in-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2053-kth-distinct-string-in-an-array) |
| [2060-check-if-an-original-string-exists-given-two-encoded-strings](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2060-check-if-an-original-string-exists-given-two-encoded-strings) |
| [2086-minimum-number-of-food-buckets-to-feed-the-hamsters](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2086-minimum-number-of-food-buckets-to-feed-the-hamsters) |
| [2124-check-if-all-as-appears-before-all-bs](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2124-check-if-all-as-appears-before-all-bs) |
| [2243-calculate-digit-sum-of-a-string](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2243-calculate-digit-sum-of-a-string) |
| [2262-total-appeal-of-a-string](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2262-total-appeal-of-a-string) |
| [2264-largest-3-same-digit-number-in-string](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2264-largest-3-same-digit-number-in-string) |
| [2911-minimum-changes-to-make-k-semi-palindromes](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2911-minimum-changes-to-make-k-semi-palindromes) |
| [2914-minimum-number-of-changes-to-make-binary-string-beautiful](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2914-minimum-number-of-changes-to-make-binary-string-beautiful) |
| [3331-find-subtree-sizes-after-changes](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3331-find-subtree-sizes-after-changes) |
| [3545-minimum-deletions-for-at-most-k-distinct-characters](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3545-minimum-deletions-for-at-most-k-distinct-characters) |
| [3561-resulting-string-after-adjacent-removals](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3561-resulting-string-after-adjacent-removals) |
| [3884-first-matching-character-from-both-ends](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3884-first-matching-character-from-both-ends) |
| [3894-traffic-signal-color](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3894-traffic-signal-color) |
| [3983-subsequence-after-one-replacement](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3983-subsequence-after-one-replacement) |
## Hash Table
|  |
| ------- |
| [0001-two-sum](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0001-two-sum) |
| [0141-linked-list-cycle](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0141-linked-list-cycle) |
| [0160-intersection-of-two-linked-lists](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0160-intersection-of-two-linked-lists) |
| [0169-majority-element](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0169-majority-element) |
| [0242-valid-anagram](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0242-valid-anagram) |
| [0383-ransom-note](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0383-ransom-note) |
| [0387-first-unique-character-in-a-string](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0387-first-unique-character-in-a-string) |
| [0389-find-the-difference](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0389-find-the-difference) |
| [0560-subarray-sum-equals-k](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0560-subarray-sum-equals-k) |
| [0705-design-hashset](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0705-design-hashset) |
| [1202-smallest-string-with-swaps](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1202-smallest-string-with-swaps) |
| [1357-apply-discount-every-n-orders](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1357-apply-discount-every-n-orders) |
| [1796-second-largest-digit-in-a-string](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1796-second-largest-digit-in-a-string) |
| [2053-kth-distinct-string-in-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2053-kth-distinct-string-in-an-array) |
| [2262-total-appeal-of-a-string](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2262-total-appeal-of-a-string) |
| [2295-replace-elements-in-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2295-replace-elements-in-an-array) |
| [2913-subarrays-distinct-element-sum-of-squares-i](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2913-subarrays-distinct-element-sum-of-squares-i) |
| [3331-find-subtree-sizes-after-changes](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3331-find-subtree-sizes-after-changes) |
| [3545-minimum-deletions-for-at-most-k-distinct-characters](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3545-minimum-deletions-for-at-most-k-distinct-characters) |
| [3842-toggle-light-bulbs](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3842-toggle-light-bulbs) |
## Two Pointers
|  |
| ------- |
| [0019-remove-nth-node-from-end-of-list](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0019-remove-nth-node-from-end-of-list) |
| [0026-remove-duplicates-from-sorted-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0026-remove-duplicates-from-sorted-array) |
| [0027-remove-element](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0027-remove-element) |
| [0075-sort-colors](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0075-sort-colors) |
| [0088-merge-sorted-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0088-merge-sorted-array) |
| [0125-valid-palindrome](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0125-valid-palindrome) |
| [0141-linked-list-cycle](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0141-linked-list-cycle) |
| [0160-intersection-of-two-linked-lists](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0160-intersection-of-two-linked-lists) |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0167-two-sum-ii-input-array-is-sorted) |
| [0283-move-zeroes](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0283-move-zeroes) |
| [0344-reverse-string](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0344-reverse-string) |
| [0832-flipping-an-image](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0832-flipping-an-image) |
| [0876-middle-of-the-linked-list](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0876-middle-of-the-linked-list) |
| [0977-squares-of-a-sorted-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0977-squares-of-a-sorted-array) |
| [1385-find-the-distance-value-between-two-arrays](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1385-find-the-distance-value-between-two-arrays) |
| [1961-check-if-string-is-a-prefix-of-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1961-check-if-string-is-a-prefix-of-array) |
| [2911-minimum-changes-to-make-k-semi-palindromes](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2911-minimum-changes-to-make-k-semi-palindromes) |
| [3884-first-matching-character-from-both-ends](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3884-first-matching-character-from-both-ends) |
| [3983-subsequence-after-one-replacement](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3983-subsequence-after-one-replacement) |
## Binary Search
|  |
| ------- |
| [0033-search-in-rotated-sorted-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0033-search-in-rotated-sorted-array) |
| [0034-find-first-and-last-position-of-element-in-sorted-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0034-find-first-and-last-position-of-element-in-sorted-array) |
| [0035-search-insert-position](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0035-search-insert-position) |
| [0069-sqrtx](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0069-sqrtx) |
| [0153-find-minimum-in-rotated-sorted-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0153-find-minimum-in-rotated-sorted-array) |
| [0162-find-peak-element](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0162-find-peak-element) |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0167-two-sum-ii-input-array-is-sorted) |
| [0278-first-bad-version](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0278-first-bad-version) |
| [0367-valid-perfect-square](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0367-valid-perfect-square) |
| [0410-split-array-largest-sum](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0410-split-array-largest-sum) |
| [0704-binary-search](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0704-binary-search) |
| [0744-find-smallest-letter-greater-than-target](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0744-find-smallest-letter-greater-than-target) |
| [0852-peak-index-in-a-mountain-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0852-peak-index-in-a-mountain-array) |
| [1201-ugly-number-iii](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1201-ugly-number-iii) |
| [1385-find-the-distance-value-between-two-arrays](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1385-find-the-distance-value-between-two-arrays) |
## Quicksort
|  |
| ------- |
| [0075-sort-colors](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0075-sort-colors) |
## Bubble Sort
|  |
| ------- |
| [0075-sort-colors](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0075-sort-colors) |
## Queue
|  |
| ------- |
| [0387-first-unique-character-in-a-string](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0387-first-unique-character-in-a-string) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
## Counting
|  |
| ------- |
| [0169-majority-element](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0169-majority-element) |
| [0383-ransom-note](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0383-ransom-note) |
| [0387-first-unique-character-in-a-string](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0387-first-unique-character-in-a-string) |
| [1267-count-servers-that-communicate](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1267-count-servers-that-communicate) |
| [2053-kth-distinct-string-in-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2053-kth-distinct-string-in-an-array) |
| [3545-minimum-deletions-for-at-most-k-distinct-characters](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3545-minimum-deletions-for-at-most-k-distinct-characters) |
## Tree
|  |
| ------- |
| [0094-binary-tree-inorder-traversal](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0094-binary-tree-inorder-traversal) |
| [0100-same-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0101-symmetric-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0102-binary-tree-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0104-maximum-depth-of-binary-tree) |
| [0110-balanced-binary-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0110-balanced-binary-tree) |
| [0111-minimum-depth-of-binary-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0111-minimum-depth-of-binary-tree) |
| [0112-path-sum](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0112-path-sum) |
| [0145-binary-tree-postorder-traversal](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0145-binary-tree-postorder-traversal) |
| [0543-diameter-of-binary-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0543-diameter-of-binary-tree) |
| [0700-search-in-a-binary-search-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0700-search-in-a-binary-search-tree) |
| [0703-kth-largest-element-in-a-stream](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0703-kth-largest-element-in-a-stream) |
| [3331-find-subtree-sizes-after-changes](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3331-find-subtree-sizes-after-changes) |
## Binary Search Tree
|  |
| ------- |
| [0700-search-in-a-binary-search-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0700-search-in-a-binary-search-tree) |
| [0703-kth-largest-element-in-a-stream](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0703-kth-largest-element-in-a-stream) |
## Binary Tree
|  |
| ------- |
| [0094-binary-tree-inorder-traversal](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0094-binary-tree-inorder-traversal) |
| [0100-same-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0101-symmetric-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0102-binary-tree-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0104-maximum-depth-of-binary-tree) |
| [0110-balanced-binary-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0110-balanced-binary-tree) |
| [0111-minimum-depth-of-binary-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0111-minimum-depth-of-binary-tree) |
| [0112-path-sum](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0112-path-sum) |
| [0145-binary-tree-postorder-traversal](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0145-binary-tree-postorder-traversal) |
| [0543-diameter-of-binary-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0543-diameter-of-binary-tree) |
| [0700-search-in-a-binary-search-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0700-search-in-a-binary-search-tree) |
| [0703-kth-largest-element-in-a-stream](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0703-kth-largest-element-in-a-stream) |
## Matrix
|  |
| ------- |
| [0832-flipping-an-image](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0832-flipping-an-image) |
| [0867-transpose-matrix](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0867-transpose-matrix) |
| [1267-count-servers-that-communicate](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1267-count-servers-that-communicate) |
| [1572-matrix-diagonal-sum](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1572-matrix-diagonal-sum) |
| [1992-find-all-groups-of-farmland](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1992-find-all-groups-of-farmland) |
| [2088-count-fertile-pyramids-in-a-land](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2088-count-fertile-pyramids-in-a-land) |
## Binary Indexed Tree
|  |
| ------- |
| [2913-subarrays-distinct-element-sum-of-squares-i](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2913-subarrays-distinct-element-sum-of-squares-i) |
## Segment Tree
|  |
| ------- |
| [2913-subarrays-distinct-element-sum-of-squares-i](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2913-subarrays-distinct-element-sum-of-squares-i) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
## Linked List
|  |
| ------- |
| [0019-remove-nth-node-from-end-of-list](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0019-remove-nth-node-from-end-of-list) |
| [0021-merge-two-sorted-lists](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0021-merge-two-sorted-lists) |
| [0083-remove-duplicates-from-sorted-list](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0083-remove-duplicates-from-sorted-list) |
| [0141-linked-list-cycle](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0141-linked-list-cycle) |
| [0160-intersection-of-two-linked-lists](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0160-intersection-of-two-linked-lists) |
| [0206-reverse-linked-list](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0206-reverse-linked-list) |
| [0237-delete-node-in-a-linked-list](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0237-delete-node-in-a-linked-list) |
| [0705-design-hashset](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0705-design-hashset) |
| [0876-middle-of-the-linked-list](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0876-middle-of-the-linked-list) |
## Depth-First Search
|  |
| ------- |
| [0094-binary-tree-inorder-traversal](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0094-binary-tree-inorder-traversal) |
| [0100-same-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0101-symmetric-tree) |
| [0104-maximum-depth-of-binary-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0104-maximum-depth-of-binary-tree) |
| [0110-balanced-binary-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0110-balanced-binary-tree) |
| [0111-minimum-depth-of-binary-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0111-minimum-depth-of-binary-tree) |
| [0112-path-sum](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0112-path-sum) |
| [0145-binary-tree-postorder-traversal](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0145-binary-tree-postorder-traversal) |
| [0543-diameter-of-binary-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0543-diameter-of-binary-tree) |
| [0672-bulb-switcher-ii](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0672-bulb-switcher-ii) |
| [1202-smallest-string-with-swaps](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1202-smallest-string-with-swaps) |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
| [1267-count-servers-that-communicate](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1267-count-servers-that-communicate) |
| [1992-find-all-groups-of-farmland](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1992-find-all-groups-of-farmland) |
| [2097-valid-arrangement-of-pairs](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2097-valid-arrangement-of-pairs) |
| [3331-find-subtree-sizes-after-changes](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3331-find-subtree-sizes-after-changes) |
## Breadth-First Search
|  |
| ------- |
| [0100-same-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0101-symmetric-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0102-binary-tree-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0104-maximum-depth-of-binary-tree) |
| [0111-minimum-depth-of-binary-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0111-minimum-depth-of-binary-tree) |
| [0112-path-sum](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0112-path-sum) |
| [0672-bulb-switcher-ii](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0672-bulb-switcher-ii) |
| [1202-smallest-string-with-swaps](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1202-smallest-string-with-swaps) |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
| [1267-count-servers-that-communicate](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1267-count-servers-that-communicate) |
| [1992-find-all-groups-of-farmland](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1992-find-all-groups-of-farmland) |
## Ternary Search
|  |
| ------- |
| [0852-peak-index-in-a-mountain-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0852-peak-index-in-a-mountain-array) |
## Floyd's Cycle Finding Algorithm
|  |
| ------- |
| [0141-linked-list-cycle](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0141-linked-list-cycle) |
## Algorithm X
|  |
| ------- |
| [0051-n-queens](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0051-n-queens) |
## Stack
|  |
| ------- |
| [0094-binary-tree-inorder-traversal](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0094-binary-tree-inorder-traversal) |
| [0145-binary-tree-postorder-traversal](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0145-binary-tree-postorder-traversal) |
| [0907-sum-of-subarray-minimums](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0907-sum-of-subarray-minimums) |
| [1047-remove-all-adjacent-duplicates-in-string](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1047-remove-all-adjacent-duplicates-in-string) |
| [2104-sum-of-subarray-ranges](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2104-sum-of-subarray-ranges) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
| [3561-resulting-string-after-adjacent-removals](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3561-resulting-string-after-adjacent-removals) |
## Boyer–Moore Majority Vote Algorithm
|  |
| ------- |
| [0169-majority-element](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0169-majority-element) |
## Design
|  |
| ------- |
| [0703-kth-largest-element-in-a-stream](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0703-kth-largest-element-in-a-stream) |
| [0705-design-hashset](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0705-design-hashset) |
| [1352-product-of-the-last-k-numbers](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1352-product-of-the-last-k-numbers) |
| [1357-apply-discount-every-n-orders](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1357-apply-discount-every-n-orders) |
## Hash Function
|  |
| ------- |
| [0705-design-hashset](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0705-design-hashset) |
## Prefix Sum
|  |
| ------- |
| [0410-split-array-largest-sum](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0410-split-array-largest-sum) |
| [0560-subarray-sum-equals-k](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0560-subarray-sum-equals-k) |
| [1352-product-of-the-last-k-numbers](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1352-product-of-the-last-k-numbers) |
| [1524-number-of-sub-arrays-with-odd-sum](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1524-number-of-sub-arrays-with-odd-sum) |
| [2256-minimum-average-difference](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2256-minimum-average-difference) |
| [3364-minimum-positive-sum-subarray](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3364-minimum-positive-sum-subarray) |
| [3500-minimum-cost-to-divide-array-into-subarrays](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3500-minimum-cost-to-divide-array-into-subarrays) |
| [3964-minimum-lights-to-illuminate-a-road](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3964-minimum-lights-to-illuminate-a-road) |
## DP on Trees
|  |
| ------- |
| [0543-diameter-of-binary-tree](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0543-diameter-of-binary-tree) |
## Heap (Priority Queue)
|  |
| ------- |
| [0215-kth-largest-element-in-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0215-kth-largest-element-in-an-array) |
| [0703-kth-largest-element-in-a-stream](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0703-kth-largest-element-in-a-stream) |
| [0912-sort-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0912-sort-an-array) |
| [1606-find-servers-that-handled-most-number-of-requests](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1606-find-servers-that-handled-most-number-of-requests) |
| [1882-process-tasks-using-servers](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1882-process-tasks-using-servers) |
| [3947-maximum-number-of-items-from-sale-ii](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3947-maximum-number-of-items-from-sale-ii) |
## Data Stream
|  |
| ------- |
| [0703-kth-largest-element-in-a-stream](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0703-kth-largest-element-in-a-stream) |
| [1352-product-of-the-last-k-numbers](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1352-product-of-the-last-k-numbers) |
## Quickselect
|  |
| ------- |
| [0215-kth-largest-element-in-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0215-kth-largest-element-in-an-array) |
## Union-Find
|  |
| ------- |
| [1202-smallest-string-with-swaps](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1202-smallest-string-with-swaps) |
| [1267-count-servers-that-communicate](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1267-count-servers-that-communicate) |
| [2076-process-restricted-friend-requests](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2076-process-restricted-friend-requests) |
## Database
|  |
| ------- |
| [0511-game-play-analysis-i](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0511-game-play-analysis-i) |
| [0584-find-customer-referee](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0584-find-customer-referee) |
| [0595-big-countries](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0595-big-countries) |
| [0620-not-boring-movies](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0620-not-boring-movies) |
| [1757-recyclable-and-low-fat-products](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1757-recyclable-and-low-fat-products) |
| [2356-number-of-unique-subjects-taught-by-each-teacher](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2356-number-of-unique-subjects-taught-by-each-teacher) |
## Ordered Set
|  |
| ------- |
| [1606-find-servers-that-handled-most-number-of-requests](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1606-find-servers-that-handled-most-number-of-requests) |
## Memoization
|  |
| ------- |
| [0070-climbing-stairs](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0070-climbing-stairs) |
## Sliding Window
|  |
| ------- |
| [3364-minimum-positive-sum-subarray](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3364-minimum-positive-sum-subarray) |
| [3411-maximum-subarray-with-equal-products](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3411-maximum-subarray-with-equal-products) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
## Monotonic Stack
|  |
| ------- |
| [0907-sum-of-subarray-minimums](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0907-sum-of-subarray-minimums) |
| [2104-sum-of-subarray-ranges](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2104-sum-of-subarray-ranges) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
## Monotonic Queue
|  |
| ------- |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
## Graph Theory
|  |
| ------- |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
| [1791-find-center-of-star-graph](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1791-find-center-of-star-graph) |
| [2076-process-restricted-friend-requests](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2076-process-restricted-friend-requests) |
| [2097-valid-arrangement-of-pairs](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2097-valid-arrangement-of-pairs) |
| [3530-maximum-profit-from-valid-topological-order-in-dag](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3530-maximum-profit-from-valid-topological-order-in-dag) |
## Combinatorics
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1201-ugly-number-iii) |
## Least Common Multiple
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1201-ugly-number-iii) |
## Euclidean Algorithm
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1201-ugly-number-iii) |
## Greatest Common Divisor
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1201-ugly-number-iii) |
## Inclusion-Exclusion Principle
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1201-ugly-number-iii) |
## Topological Sort
|  |
| ------- |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
| [3530-maximum-profit-from-valid-topological-order-in-dag](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3530-maximum-profit-from-valid-topological-order-in-dag) |
## Directed Acyclic Graph
|  |
| ------- |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
## Eulerian Circuit
|  |
| ------- |
| [2097-valid-arrangement-of-pairs](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2097-valid-arrangement-of-pairs) |
## Eulerian Path
|  |
| ------- |
| [2097-valid-arrangement-of-pairs](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2097-valid-arrangement-of-pairs) |
## Semi-Eulerian Graph
|  |
| ------- |
| [2097-valid-arrangement-of-pairs](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/2097-valid-arrangement-of-pairs) |
## Merge Sort
|  |
| ------- |
| [0912-sort-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0912-sort-an-array) |
## Bucket Sort
|  |
| ------- |
| [0912-sort-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0912-sort-an-array) |
## Radix Sort
|  |
| ------- |
| [0912-sort-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0912-sort-an-array) |
## Counting Sort
|  |
| ------- |
| [0912-sort-an-array](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0912-sort-an-array) |
## Newton's Method
|  |
| ------- |
| [0069-sqrtx](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0069-sqrtx) |
## Li Chao Tree
|  |
| ------- |
| [3500-minimum-cost-to-divide-array-into-subarrays](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3500-minimum-cost-to-divide-array-into-subarrays) |
## Brainteaser
|  |
| ------- |
| [0319-bulb-switcher](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0319-bulb-switcher) |
## Bitmask
|  |
| ------- |
| [3530-maximum-profit-from-valid-topological-order-in-dag](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/3530-maximum-profit-from-valid-topological-order-in-dag) |
## Interactive
|  |
| ------- |
| [0278-first-bad-version](https://github.com/Mohd-Dilshan/dsa-leetcode-practice/tree/master/0278-first-bad-version) |
<!---LeetCode Topics End-->