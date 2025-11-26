package org.practice.streams;

import java.util.stream.IntStream;

public class PalindromeCheckStream {

    public static boolean isPalindrome(String s) {
        return IntStream.range(0,s.length()/2)
                .allMatch(i -> s.charAt(i) == s.charAt(s.length()-i-1));
    }

    public static void main(String[] args) {
        System.out.println("checking madam : " + isPalindrome("madam"));
        System.out.println("checking sunny : " + isPalindrome("sunny"));
    }

}
