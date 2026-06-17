package org.stringutils;

import org.apache.commons.lang3.StringUtils;

public class StringProcessor {
    public static String reverse(String s) {
        return StringUtils.reverse(s);
    }

    public static String capitalize(String s) {
        return StringUtils.capitalize(s);
    }

    public static boolean isPalindrome(String s) {
        String clean = s.toLowerCase().replaceAll("\\s", "");
        return clean.equals(StringUtils.reverse(clean));
    }
}
