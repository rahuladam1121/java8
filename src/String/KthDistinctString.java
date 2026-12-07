package String;/*
A distinct string is a string that is present only once in an array.
Given an array of strings arr, and an integer k, return the kth distinct string present in arr. If there are fewer than k distinct strings, return an empty string "".
Note that the strings are considered in the order in which they appear in the array.

Example 1:
Input: arr = ["d","b","c","b","c","a"], k = 2
Output: "a"
Explanation:
The only distinct strings in arr are "d" and "a".
"d" appears 1st, so it is the 1st distinct string.
"a" appears 2nd, so it is the 2nd distinct string.
Since k == 2, "a" is returned.

Example 2:
Input: arr = ["aaa","aa","a"], k = 1
Output: "aaa"
Explanation:
All strings in arr are distinct, so the 1st string "aaa" is returned.

Example 3:
Input: arr = ["a","b","a"], k = 3
Output: ""
Explanation:
The only distinct string is "b". Since there are fewer than 3 distinct strings, we return an empty string "".
 */

import java.util.*;
import java.util.stream.Collectors;

public class KthDistinctString {
    public static void main(String[] args) {

        String[] arr = {"d","b","c","b","c","a"};
        int k = 2;
        System.out.println(findDistinctString(arr,k));
    }

    private static String findDistinctString(String[] arr, int k) {

        LinkedHashMap<String, Long> frequencyMap = Arrays.stream(arr)
                .collect(Collectors.groupingBy(s -> s, LinkedHashMap::new, Collectors.counting()));

        // Collect distinct strings in order
        List<String> distinctStrings = frequencyMap.entrySet().stream()
                .filter(entry -> entry.getValue() == 1) // Keep only distinct strings
                .map(Map.Entry::getKey) // Extract only the keys
                .collect(Collectors.toList());

        // Return the kth distinct string or empty string if not enough distinct elements
        return (k <= distinctStrings.size()) ? distinctStrings.get(k - 1) : "";
    }
}

































