package org.practice.streams;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class LeetCodeProblems {

    // 1. Sum of all even numbers in array using streams
    public static int sumOfEvens(int[] nums) {
        return Arrays.stream(nums)
                .filter(n -> n%2==0)
                .sum();
    }

    // 2. Count words longer than 3 characters
    public static long countLongWords(String[] words) {
        return Arrays.stream(words)
                .filter(w -> w.length()>3)
                .count();
    }

    // 3. Return distinct sorted list from int array
    public static List<Integer> distinctSorted(int[] nums) {
        return Arrays.stream(nums)
                .distinct()
                .sorted()
                .boxed()
                .collect(Collectors.toList());
    }

    // 4. Merge two arrays, remove duplicates, return sorted list
    public static List<Integer> mergeUniqueSorted(int[] a, int[] b) {
        return IntStream.concat(Arrays.stream(a), Arrays.stream(b))
                .distinct()
                .sorted()
                .boxed()
                .collect(Collectors.toList());
    }

    // 5. First non-repeating character in string
    public static Optional<Character> firstNonRepeatingChar(String s) {

        Map<Character, Long> count= s.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()));

        return count.entrySet().stream()
                .filter(c -> c.getValue()==1)
                .map(Map.Entry::getKey)
                .findFirst();
    }

    // 6. Check if two strings are anagrams (use streams to sort chars)
    public static boolean areAnagrams(String a, String b) {
        String sortedA = a.chars()
                .sorted()
                .mapToObj(c-> String.valueOf((char)c))
                .collect(Collectors.joining());

        String sortedB = b.chars()
                .sorted()
                .collect(StringBuilder::new,
                        StringBuilder::appendCodePoint,
                        StringBuilder::append)
                .toString();

        return sortedA.equals(sortedB);
    }

    // 7. Return top 3 most frequent numbers
    public static List<Integer> top3Frequent(int[] nums) {
        return Arrays.stream(nums)
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .sorted((e1,e2) -> Long.compare(e1.getValue(), e2.getValue()))
                .limit(3)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    // 8. Group words by length using Collectors.groupingBy
    public static Map<Integer, List<String>> groupByLength(List<String> words) {
        return words.stream()
                .collect(Collectors.groupingBy(String::length));
    }

    // 9. Partition numbers into even and odd
    public static Map<Boolean, List<Integer>> partitionEvenOdd(List<Integer> nums) {
        return nums.stream()
                .collect(Collectors.partitioningBy(n->n%2==0));
    }

    // 10. Return the maximum product of any two numbers in array
    public static int maxProductOfTwo(int[] nums) {
        List<Integer> numbers = Arrays.stream(nums)
                .boxed()
                .sorted()
                .toList();
        return numbers.getLast()*numbers.get(numbers.size()-2);
    }

    // 11. Check if any pair adds up to target (two-sum existence)
    // No loops allowed — must still use stream logic
    public static boolean hasTwoSum(int[] nums, int target) {
        Set<Integer> matches = new HashSet<Integer>();
        return Arrays.stream(nums).anyMatch(n -> {
            if (matches.contains(target-n))
                return true;
            matches.add(n);
            return false;
        });
    }

    // 12. Flatten List<List<Integer>> and return the average
    public static double averageOfNested(List<List<Integer>> nested) {

        return nested.stream()
                .flatMap(List::stream)
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 10, 4, 4, 4};
        System.out.println("sumOfEvens = " + sumOfEvens(arr));

        String[] words = {"java", "aa", "spring", "boot", "api"};
        System.out.println("countLongWords = " + countLongWords(words));

        System.out.println("distinctSorted = " + distinctSorted(arr));
        System.out.println("mergeUniqueSorted = " + mergeUniqueSorted(new int[]{1, 2, 3}, new int[]{3, 4, 5}));

        System.out.println("firstNonRepeatingChar('swiss') = " + firstNonRepeatingChar("swiss"));

        System.out.println("areAnagrams('listen','silent') = " + areAnagrams("listen", "silent"));

        System.out.println("top3Frequent = " + top3Frequent(arr));

        System.out.println("groupByLength = " + groupByLength(Arrays.asList("hi", "java", "code", "me")));

        System.out.println("partitionEvenOdd = " + partitionEvenOdd(Arrays.asList(1, 2, 3, 4, 5, 6)));

        System.out.println("maxProductOfTwo = " + maxProductOfTwo(new int[]{-10, -3, 5, 6, -2}));

        System.out.println("hasTwoSum target=7 -> " + hasTwoSum(new int[]{1, 2, 3, 4, 5}, 7));

        List<List<Integer>> nested = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4, 5)
        );
        System.out.println("averageOfNested = " + averageOfNested(nested));
    }

}
