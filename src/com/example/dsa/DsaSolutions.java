package com.example.dsa;

import java.util.*;

public class DsaSolutions {

    // Problem 1: number of unique elements
    // Example: [1,2,2,3,4,4] -> 4
    public static int countUnique(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        Set<Integer> set = new HashSet<>();
        for (int v : arr) set.add(v);
        return set.size();
    }

    // Problem 2: first non-repeating character in a string
    // Example: "aabbcde" -> 'c', return Character or null if none
    public static Character firstNonRepeatingChar(String s) {
        if (s == null || s.length() == 0) return null;
        // Count frequencies in one pass
        Map<Character, Integer> freq = new LinkedHashMap<>();
        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        // LinkedHashMap keeps insertion order; find first with count == 1
        for (Map.Entry<Character, Integer> e : freq.entrySet()) {
            if (e.getValue() == 1) return e.getKey();
        }
        return null;
    }

    // Problem 3: balanced parentheses
    // Example: "(()())" -> true, empty string -> true
    public static boolean isBalancedParentheses(String s) {
        if (s == null || s.length() == 0) return true;
        int balance = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') balance++;
            else if (c == ')') {
                balance--;
                if (balance < 0) return false; 
            }
        }
        return balance == 0;
    }

    // A simple main to demo the functions
    public static void main(String[] args) {
        // Problem 1 demo
        int[] arr = {1, 2, 2, 3, 4, 4};
        System.out.println("Unique count (expected 4): " + countUnique(arr));
        System.out.println("Empty array (expected 0): " + countUnique(new int[]{}));

        // Problem 2 demo
        String s1 = "aabbcde";
        System.out.println("First non-repeating (expected 'c'): " + firstNonRepeatingChar(s1));
        String s2 = "aabb";
        System.out.println("First non-repeating (expected null): " + firstNonRepeatingChar(s2));

        // Problem 3 demo
        String p1 = "(()())";
        System.out.println("Balanced (expected true): " + isBalancedParentheses(p1));
        String p2 = "";
        System.out.println("Empty string balanced (expected true): " + isBalancedParentheses(p2));
        String p3 = "())(";
        System.out.println("Unbalanced (expected false): " + isBalancedParentheses(p3));
    }
}
