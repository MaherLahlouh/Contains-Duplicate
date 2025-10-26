//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean containsDuplicate(int []nums){
        Set<Integer> set=new HashSet();
        for (int i=0; i<nums.length; i++){
            if (set.contains(nums[i])){
                return true;
            }else{
                set.add(nums[i]);
            }
        }
        return false;
    }
}

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // Test Case 1: Contains duplicate
        int[] nums1 = {1, 2, 3, 1};
        System.out.println("Test 1: " + solution.containsDuplicate(nums1)); // Expected: true

        // Test Case 2: No duplicates
        int[] nums2 = {1, 2, 3, 4};
        System.out.println("Test 2: " + solution.containsDuplicate(nums2)); // Expected: false

        // Test Case 3: Multiple duplicates
        int[] nums3 = {1, 1, 1, 3, 3, 4, 3, 2, 4, 2};
        System.out.println("Test 3: " + solution.containsDuplicate(nums3)); // Expected: true

        // Test Case 4: Single element
        int[] nums4 = {1};
        System.out.println("Test 4: " + solution.containsDuplicate(nums4)); // Expected: false

        // Test Case 5: Empty array
        int[] nums5 = {};
        System.out.println("Test 5: " + solution.containsDuplicate(nums5)); // Expected: false
    }
}