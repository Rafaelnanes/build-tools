package com.example;

import org.apache.commons.lang3.tuple.Pair;

public class SimpleApp {
    public static void main(String[] args) {
        // Uses the method from my-lib
        System.out.println(MyLib.getMyString());
        
        // Uses the api dependency exposed by my-lib
        Pair<String, String> p = MyLib.getMyPair();
        System.out.println("Pair: " + p.getLeft() + " " + p.getRight());
    }
}
