# DSA Solutions - Java (Eclipse)

Solutions for three DSA problems:
1. Count unique integers in an array.
2. Return the first non-repeating character in a string.
3. Check if a string has balanced parentheses.

## How to run (command line)
1. Compile:
   javac -d bin src/com/example/dsa/DsaSolutions.java

2. Run:
   java -cp bin com.example.dsa.DsaSolutions

## Design decisions & assumptions
- Input nulls are handled: `countUnique(null)` -> 0, `firstNonRepeatingChar(null)` -> null, `isBalancedParentheses(null)` -> true.
- For `firstNonRepeatingChar`, all characters considered (case-sensitive).
- `isBalancedParentheses` ignores non-parenthesis characters.

## Complexity
- `countUnique`: O(n) time, O(n) space.
- `firstNonRepeatingChar`: O(n) time, O(n) space.
- `isBalancedParentheses`: O(n) time, O(1) extra space.

## License
MIT
