package com.kizzyjune.gamecorruptor9000;

import java.util.concurrent.ThreadLocalRandom;

public class StringUtils {
    public static String randomise(String in) {
        final char[] chars = in.toCharArray();
        int index = 0;
        final StringBuilder sb = new StringBuilder();
        while (index != in.length()) {
            sb.append(chars[ThreadLocalRandom.current().nextInt(0,in.length())]);
            index++;
        }
        return sb.toString();
    }
}