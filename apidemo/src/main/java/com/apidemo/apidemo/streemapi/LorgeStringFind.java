package com.apidemo.apidemo.streemapi;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LorgeStringFind {
    public static void main(String[] args) {
        //find long string
        List<String> list = Arrays.asList("apple", "banana", "mango");
        Map<Integer, List<String>> collect = list.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(collect);
        System.out.println("hello");
        System.out.println("Tushar Bhalelu");
    }
}
