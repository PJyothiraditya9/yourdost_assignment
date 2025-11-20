Second Largest Unique Number

Problem

Given an array of integers, return the second largest unique number in the array.
If no such value exists, return -1.

Examples

Input:
[3, 5, 2, 5, 6, 6, 1]
Output:
5

Input:
[7, 7, 7]
Output:
-1

Approach

Traverse the array once.

Maintain two variables:

largest

secondLargest

Skip values equal to the current largest or second largest (to ensure uniqueness).

Update largest and second largest while scanning.

If second largest doesn’t exist, return -1.

Time Complexity: O(n)
Space Complexity: O(1)

Java Code
public class SecLargeUni {
    public static int secondLargestUnique(int[] nums) {
        Integer largest = null;
        Integer secondLargest = null;

        for (int num : nums) {
            if (largest != null && num == largest) continue;
            if (secondLargest != null && num == secondLargest) continue;

            if (largest == null || num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (secondLargest == null || num > secondLargest) {
                secondLargest = num;
            }
        }

        return secondLargest == null ? -1 : secondLargest;
    }

    public static void main(String[] args) {
        int[] arr1 = {3, 5, 2, 5, 6, 6, 1};
        int[] arr2 = {7, 7, 7};

        System.out.println(secondLargestUnique(arr1)); // 5
        System.out.println(secondLargestUnique(arr2)); // -1
    }
}

How to Run

Inside the directory containing the file:

javac SecLargeUni.java
java SecLargeUni

Notes

No sorting used.
Single pass, optimal solution.