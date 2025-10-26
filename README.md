Contains Duplicate Checker
This Java program determines whether an array of integers contains any duplicate values.

📌 Problem Statement
Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.

🔍 Approach
Data Structure Used: HashSet for O(1) average-time complexity lookups and insertions.
Algorithm:
Iterate through each element in the input array.
For each element, check if it already exists in the set.
If it does, return true immediately (duplicate found).
If the loop completes without finding duplicates, return false.
Time Complexity: O(n) — where n is the number of elements in the array.
Space Complexity: O(n) — in the worst case (all elements are unique), the set stores all n elements.