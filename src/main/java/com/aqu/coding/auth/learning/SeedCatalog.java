package com.aqu.coding.auth.learning;

import java.time.Instant;
import java.util.*;

/** Curated beginner-through-advanced Java console challenges with public and hidden tests. */
public final class SeedCatalog {
    private SeedCatalog() {}
    private static final String STARTER = "import java.util.*;\npublic class Main {\n    public static void main(String[] args) {\n        Scanner sc = new Scanner(System.in);\n        // Write your solution here.\n    }\n}\n";
    public static List<CodingProblem> initialProblems() {
        List<CodingProblem> items = new ArrayList<>();
        Instant initial = Instant.parse("2026-01-01T00:00:00Z");
        items.add(new CodingProblem("A01", "Sum of Two Numbers", "Basics", Difficulty.EASY, "Read two integers A and B. Print their sum.\nInput: A B on one line.\nOutput: one integer.", STARTER, List.of(
                new TestCase("2 3\n", "5", true),
                new TestCase("-9 5\n", "-4", true),
                new TestCase("0 0\n", "0", false),
                new TestCase("100000 9999\n", "109999", false),
                new TestCase("-100 -200\n", "-300", false)
        ), "system", true, initial));
        items.add(new CodingProblem("A02", "Maximum of Three", "Basics", Difficulty.EASY, "Read three integers and print the largest value. Equal values are allowed.", STARTER, List.of(
                new TestCase("3 7 5\n", "7", true),
                new TestCase("-4 -8 -1\n", "-1", true),
                new TestCase("8 8 2\n", "8", false),
                new TestCase("0 0 0\n", "0", false),
                new TestCase("100 -10 99\n", "100", false)
        ), "system", true, initial));
        items.add(new CodingProblem("A03", "Even or Odd", "Conditions", Difficulty.EASY, "Read an integer N and print EVEN if N is even, otherwise print ODD. Use uppercase letters.", STARTER, List.of(
                new TestCase("12\n", "EVEN", true),
                new TestCase("7\n", "ODD", true),
                new TestCase("0\n", "EVEN", false),
                new TestCase("-9\n", "ODD", false),
                new TestCase("-20\n", "EVEN", false)
        ), "system", true, initial));
        items.add(new CodingProblem("A04", "Factorial", "Loops", Difficulty.EASY, "Read N (0 <= N <= 12). Print N! where 0! = 1.", STARTER, List.of(
                new TestCase("5\n", "120", true),
                new TestCase("0\n", "1", true),
                new TestCase("1\n", "1", false),
                new TestCase("10\n", "3628800", false),
                new TestCase("12\n", "479001600", false)
        ), "system", true, initial));
        items.add(new CodingProblem("A05", "Fibonacci Number", "Loops", Difficulty.EASY, "Read N (0 <= N <= 40). Print the Nth Fibonacci number. F(0)=0, F(1)=1.", STARTER, List.of(
                new TestCase("7\n", "13", true),
                new TestCase("0\n", "0", true),
                new TestCase("1\n", "1", false),
                new TestCase("20\n", "6765", false),
                new TestCase("40\n", "102334155", false)
        ), "system", true, initial));
        items.add(new CodingProblem("A06", "Sum of Digits", "Loops", Difficulty.EASY, "Read a nonnegative integer N (0 <= N <= 10^12). Print the sum of its decimal digits.", STARTER, List.of(
                new TestCase("12345\n", "15", true),
                new TestCase("0\n", "0", true),
                new TestCase("90909\n", "27", false),
                new TestCase("1000000000000\n", "1", false),
                new TestCase("55555\n", "25", false)
        ), "system", true, initial));
        items.add(new CodingProblem("A07", "Greatest Common Divisor", "Math", Difficulty.EASY, "Read two positive integers A and B (<= 10^9). Print gcd(A,B).", STARTER, List.of(
                new TestCase("48 18\n", "6", true),
                new TestCase("7 13\n", "1", true),
                new TestCase("120 120\n", "120", false),
                new TestCase("1000000000 2\n", "2", false),
                new TestCase("84 36\n", "12", false)
        ), "system", true, initial));
        items.add(new CodingProblem("A08", "Prime or Composite", "Math", Difficulty.EASY, "Read N (1 <= N <= 10^6). Print PRIME if N is prime; otherwise print NOT PRIME.", STARTER, List.of(
                new TestCase("13\n", "PRIME", true),
                new TestCase("15\n", "NOT PRIME", true),
                new TestCase("1\n", "NOT PRIME", false),
                new TestCase("2\n", "PRIME", false),
                new TestCase("999983\n", "PRIME", false),
                new TestCase("999981\n", "NOT PRIME", false)
        ), "system", true, initial));
        items.add(new CodingProblem("A09", "Array Sum", "Arrays", Difficulty.EASY, "Read N (1..100), followed by N integers. Print their sum. Each number fits in a signed 32-bit integer; use long for the sum.", STARTER, List.of(
                new TestCase("4\n1 2 3 4\n", "10", true),
                new TestCase("3\n-10 5 3\n", "-2", true),
                new TestCase("1\n0\n", "0", false),
                new TestCase("5\n1000000000 1000000000 1000000000 1000000000 1000000000\n", "5000000000", false)
        ), "system", true, initial));
        items.add(new CodingProblem("A10", "Array Maximum", "Arrays", Difficulty.EASY, "Read N >= 1 followed by N integers. Print the largest element.", STARTER, List.of(
                new TestCase("5\n2 9 1 6 5\n", "9", true),
                new TestCase("3\n-3 -1 -7\n", "-1", true),
                new TestCase("1\n42\n", "42", false),
                new TestCase("4\n8 8 8 8\n", "8", false)
        ), "system", true, initial));
        items.add(new CodingProblem("A11", "Count Positive Values", "Arrays", Difficulty.EASY, "Read N followed by N integers. Print how many are strictly greater than zero.", STARTER, List.of(
                new TestCase("5\n-1 0 2 3 -4\n", "2", true),
                new TestCase("3\n0 0 0\n", "0", true),
                new TestCase("4\n1 2 3 4\n", "4", false),
                new TestCase("4\n-1 -2 -3 -4\n", "0", false)
        ), "system", true, initial));
        items.add(new CodingProblem("A12", "Linear Search", "Arrays", Difficulty.EASY, "Read N followed by N integers, then target X. Print the zero-based index of its FIRST occurrence, or -1 if absent.", STARTER, List.of(
                new TestCase("5\n4 8 8 2 1\n8\n", "1", true),
                new TestCase("3\n10 20 30\n5\n", "-1", true),
                new TestCase("1\n7\n7\n", "0", false),
                new TestCase("5\n-2 -2 0 3 4\n-2\n", "0", false)
        ), "system", true, initial));
        items.add(new CodingProblem("A13", "Reverse a Word", "Strings", Difficulty.EASY, "Read one word with no spaces. Print its characters in reverse order.", STARTER, List.of(
                new TestCase("hello\n", "olleh", true),
                new TestCase("Java\n", "avaJ", true),
                new TestCase("a\n", "a", false),
                new TestCase("abcdedcba\n", "abcdedcba", false)
        ), "system", true, initial));
        items.add(new CodingProblem("A14", "Count Vowels", "Strings", Difficulty.EASY, "Read one line of text (may contain spaces). Count a,e,i,o,u, case-insensitively; print the count.", STARTER, List.of(
                new TestCase("Al Quds University\n", "6", true),
                new TestCase("rhythm\n", "0", true),
                new TestCase("AEIOU aeiou\n", "10", false),
                new TestCase("123 !\n", "0", false)
        ), "system", true, initial));
        items.add(new CodingProblem("A15", "Palindrome Word", "Strings", Difficulty.EASY, "Read a single word containing only English letters. Print YES if it is a palindrome ignoring letter case; otherwise NO.", STARTER, List.of(
                new TestCase("Level\n", "YES", true),
                new TestCase("coding\n", "NO", true),
                new TestCase("A\n", "YES", false),
                new TestCase("AbBa\n", "YES", false)
        ), "system", true, initial));
        items.add(new CodingProblem("A16", "Decimal to Binary", "Math", Difficulty.EASY, "Read a nonnegative integer N (0..10^9). Print its base-2 representation without leading zeros. Print 0 for N=0.", STARTER, List.of(
                new TestCase("10\n", "1010", true),
                new TestCase("0\n", "0", true),
                new TestCase("1\n", "1", false),
                new TestCase("255\n", "11111111", false),
                new TestCase("1000000000\n", "111011100110101100101000000000", false)
        ), "system", true, initial));
        items.add(new CodingProblem("B01", "Sort Ascending", "Sorting", Difficulty.MEDIUM, "Read N (1..100) followed by N integers. Print the sorted integers in ascending order, separated by one space. No trailing spaces.", STARTER, List.of(
                new TestCase("5\n9 1 4 4 2\n", "1 2 4 4 9", true),
                new TestCase("3\n-3 0 -1\n", "-3 -1 0", true),
                new TestCase("1\n9\n", "9", false),
                new TestCase("4\n5 5 5 5\n", "5 5 5 5", false),
                new TestCase("6\n100 -100 0 9 -10 11\n", "-100 -10 0 9 11 100", false)
        ), "system", true, initial));
        items.add(new CodingProblem("B02", "Unique Sorted Values", "Sorting", Difficulty.MEDIUM, "Read N followed by N integers. Print distinct values in ascending order, separated by single spaces.", STARTER, List.of(
                new TestCase("6\n3 1 3 2 2 1\n", "1 2 3", true),
                new TestCase("4\n-2 -1 -2 0\n", "-2 -1 0", true),
                new TestCase("1\n7\n", "7", false),
                new TestCase("5\n9 9 9 9 9\n", "9", false)
        ), "system", true, initial));
        items.add(new CodingProblem("B03", "Second Largest Distinct", "Arrays", Difficulty.MEDIUM, "Read N (2..100) followed by N integers. Print the second largest DISTINCT value; if all elements are equal, print NONE.", STARTER, List.of(
                new TestCase("5\n7 7 2 9 9\n", "7", true),
                new TestCase("4\n5 5 5 5\n", "NONE", true),
                new TestCase("4\n-1 -2 -3 -4\n", "-2", false),
                new TestCase("2\n10 20\n", "10", false)
        ), "system", true, initial));
        items.add(new CodingProblem("B04", "Binary Search", "Searching", Difficulty.MEDIUM, "Read N (1..100), then N integers in strictly increasing order, then target X. Print its zero-based index, or -1 if absent.", STARTER, List.of(
                new TestCase("5\n1 3 5 7 9\n7\n", "3", true),
                new TestCase("3\n-5 0 5\n2\n", "-1", true),
                new TestCase("1\n99\n99\n", "0", false),
                new TestCase("4\n-9 -2 10 30\n-9\n", "0", false)
        ), "system", true, initial));
        items.add(new CodingProblem("B05", "Rotate Right", "Arrays", Difficulty.MEDIUM, "Read N followed by N integers. Rotate the array one position to the right and print it as space-separated integers.", STARTER, List.of(
                new TestCase("4\n1 2 3 4\n", "4 1 2 3", true),
                new TestCase("1\n8\n", "8", true),
                new TestCase("5\n-1 0 4 7 9\n", "9 -1 0 4 7", false),
                new TestCase("2\n5 5\n", "5 5", false)
        ), "system", true, initial));
        items.add(new CodingProblem("B06", "Balanced Parentheses", "Stacks", Difficulty.MEDIUM, "Read one string consisting of only ( and ) characters (length <= 2000). Print YES if all parentheses are balanced, otherwise NO.", STARTER, List.of(
                new TestCase("(())()\n", "YES", true),
                new TestCase("(()\n", "NO", true),
                new TestCase(")(()\n", "NO", false),
                new TestCase("()()()\n", "YES", false),
                new TestCase("())(()\n", "NO", false)
        ), "system", true, initial));
        items.add(new CodingProblem("B07", "Anagram Check", "Strings", Difficulty.MEDIUM, "Read two lowercase English words on separate lines (no spaces). Print YES if they contain exactly the same multiset of letters.", STARTER, List.of(
                new TestCase("listen\nsilent\n", "YES", true),
                new TestCase("java\npython\n", "NO", true),
                new TestCase("aabb\nabab\n", "YES", false),
                new TestCase("a\na\n", "YES", false),
                new TestCase("ab\naab\n", "NO", false)
        ), "system", true, initial));
        items.add(new CodingProblem("B08", "First Unique Character", "Strings", Difficulty.MEDIUM, "Read a lowercase English word. Print its first character that appears exactly once; print NONE if every character repeats.", STARTER, List.of(
                new TestCase("swiss\n", "w", true),
                new TestCase("aabb\n", "NONE", true),
                new TestCase("leetcode\n", "l", false),
                new TestCase("z\n", "z", false),
                new TestCase("aabbcdd\n", "c", false)
        ), "system", true, initial));
        items.add(new CodingProblem("B09", "Pair Sum Count", "Arrays", Difficulty.MEDIUM, "Read N (1..100), then N integers, then target K. Count pairs of indices (i,j) with i<j and A[i]+A[j]=K. Print the count.", STARTER, List.of(
                new TestCase("5\n1 4 2 3 3\n5\n", "3", true),
                new TestCase("4\n0 0 0 0\n0\n", "6", true),
                new TestCase("3\n1 2 3\n100\n", "0", false),
                new TestCase("5\n-2 2 -2 2 0\n0\n", "4", false)
        ), "system", true, initial));
        items.add(new CodingProblem("B10", "Maximum Subarray Sum", "Dynamic Programming", Difficulty.MEDIUM, "Read N (1..1000), then N integers. Print the maximum possible sum of a non-empty contiguous subarray. All values may be negative.", STARTER, List.of(
                new TestCase("8\n-2 -3 4 -1 -2 1 5 -3\n", "7", true),
                new TestCase("3\n-5 -2 -7\n", "-2", true),
                new TestCase("1\n0\n", "0", false),
                new TestCase("5\n1 2 3 4 5\n", "15", false),
                new TestCase("6\n4 -1 2 1 -7 9\n", "9", false)
        ), "system", true, initial));
        items.add(new CodingProblem("B11", "Matrix Trace", "Matrices", Difficulty.MEDIUM, "Read N (1..20), then an N by N integer matrix in row-major order. Print the sum of its diagonal elements A[i][i].", STARTER, List.of(
                new TestCase("2\n1 2\n3 4\n", "5", true),
                new TestCase("3\n1 2 3\n4 5 6\n7 8 9\n", "15", true),
                new TestCase("1\n-8\n", "-8", false),
                new TestCase("2\n0 7\n9 -10\n", "-10", false)
        ), "system", true, initial));
        items.add(new CodingProblem("B12", "Prefix Sum Queries", "Arrays", Difficulty.MEDIUM, "Read N and Q, then N integers, then Q lines L R using 1-based inclusive indices. Print one range sum per line.", STARTER, List.of(
                new TestCase("5 3\n1 2 3 4 5\n1 5\n2 4\n3 3\n", "15\n9\n3", true),
                new TestCase("3 2\n-5 0 8\n1 2\n2 3\n", "-5\n8", true),
                new TestCase("1 1\n100\n1 1\n", "100", false),
                new TestCase("4 2\n5 5 5 5\n1 1\n3 4\n", "5\n10", false)
        ), "system", true, initial));
        items.add(new CodingProblem("C01", "Longest Increasing Subsequence", "Dynamic Programming", Difficulty.HARD, "Read N (1..200) and N integers. Print the length of the longest strictly increasing subsequence (not necessarily contiguous).", STARTER, List.of(
                new TestCase("6\n10 9 2 5 3 7\n", "3", true),
                new TestCase("5\n5 4 3 2 1\n", "1", true),
                new TestCase("6\n1 2 3 4 5 6\n", "6", false),
                new TestCase("8\n4 10 4 3 8 9 1 12\n", "4", false)
        ), "system", true, initial));
        items.add(new CodingProblem("C02", "Longest Common Subsequence", "Dynamic Programming", Difficulty.HARD, "Read two non-empty lowercase words A and B (each length <= 100). Print the length of their longest common subsequence.", STARTER, List.of(
                new TestCase("abcde\nace\n", "3", true),
                new TestCase("abc\ndef\n", "0", true),
                new TestCase("aaaa\naa\n", "2", false),
                new TestCase("abcd\nabcd\n", "4", false),
                new TestCase("aggtab\ngxtxayb\n", "4", false)
        ), "system", true, initial));
        items.add(new CodingProblem("C03", "Edit Distance", "Dynamic Programming", Difficulty.HARD, "Read two non-empty lowercase words. Print the minimum number of single-character insertions, deletions, or replacements needed to transform the first into the second.", STARTER, List.of(
                new TestCase("kitten\nsitting\n", "3", true),
                new TestCase("abc\nabc\n", "0", true),
                new TestCase("a\nbc\n", "2", false),
                new TestCase("flaw\nlawn\n", "2", false)
        ), "system", true, initial));
        items.add(new CodingProblem("C04", "0/1 Knapsack", "Dynamic Programming", Difficulty.HARD, "Read N and capacity W (N <= 30, W <= 1000). Then N lines contain weight and value (nonnegative). Each item may be chosen at most once. Print maximum total value with total weight <= W.", STARTER, List.of(
                new TestCase("3 5\n2 3\n3 4\n4 5\n", "7", true),
                new TestCase("4 7\n1 1\n3 4\n4 5\n5 7\n", "9", true),
                new TestCase("2 1\n2 5\n3 6\n", "0", false),
                new TestCase("4 10\n5 10\n5 10\n3 5\n2 4\n", "20", false)
        ), "system", true, initial));
        items.add(new CodingProblem("C05", "Graph Shortest Hops", "Graphs", Difficulty.HARD, "Read N M S (vertices 1..N, undirected graph). Then M lines each contain an edge U V. Print the shortest edge count from S to every vertex 1..N, using -1 if unreachable. Constraints: N<=1000, M<=3000.", STARTER, List.of(
                new TestCase("4 3 1\n1 2\n2 3\n1 4\n", "0 1 2 1", true),
                new TestCase("5 2 3\n1 2\n3 4\n", "-1 -1 0 1 -1", true),
                new TestCase("1 0 1\n", "0", false),
                new TestCase("5 5 2\n1 2\n2 3\n3 4\n4 5\n1 5\n", "1 0 1 2 2", false)
        ), "system", true, initial));
        items.add(new CodingProblem("C06", "Minimum Coin Change", "Dynamic Programming", Difficulty.HARD, "Read N and target S (N<=25, S<=1000). Then N positive coin denominations. You may use each denomination UNLIMITED times. Print minimum coins required to reach S exactly, or -1 if impossible.", STARTER, List.of(
                new TestCase("3 11\n1 5 7\n", "3", true),
                new TestCase("2 3\n2 4\n", "-1", true),
                new TestCase("1 0\n7\n", "0", false),
                new TestCase("3 14\n4 7 10\n", "2", false),
                new TestCase("2 9\n3 5\n", "3", false)
        ), "system", true, initial));
        items.add(new CodingProblem("C07", "Merge Two Sorted Arrays", "Sorting", Difficulty.HARD, "Read N M (1..100), then N sorted integers, then M sorted integers. Print all N+M integers merged in nondecreasing order, separated by single spaces.", STARTER, List.of(
                new TestCase("3 3\n1 3 5\n2 4 6\n", "1 2 3 4 5 6", true),
                new TestCase("1 2\n-3\n0 9\n", "-3 0 9", true),
                new TestCase("3 2\n1 1 1\n1 1\n", "1 1 1 1 1", false),
                new TestCase("2 2\n-10 2\n-9 3\n", "-10 -9 2 3", false)
        ), "system", true, initial));
        items.add(new CodingProblem("C08", "Count Subsets With Target Sum", "Dynamic Programming", Difficulty.HARD, "Read N and target S (1 <= N <= 20, 0 <= S <= 1000), then N positive integers. Print the number of subsets of indices whose elements sum to S. The empty subset counts if S=0.", STARTER, List.of(
                new TestCase("4 5\n1 2 3 4\n", "2", true),
                new TestCase("3 7\n2 2 2\n", "0", true),
                new TestCase("3 0\n1 2 3\n", "1", false),
                new TestCase("5 4\n1 1 1 1 1\n", "5", false)
        ), "system", true, initial));
        return List.copyOf(items);
    }
}
