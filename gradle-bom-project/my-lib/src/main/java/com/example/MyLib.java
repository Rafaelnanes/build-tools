package com.example;

import org.apache.commons.lang3.tuple.Pair;

public class MyLib {
    public static String getMyString() {
        return "my-string-1";
    }

    public static Pair<String, String> getMyPair() {
        return Pair.of("Hello", "World");
    }
}
