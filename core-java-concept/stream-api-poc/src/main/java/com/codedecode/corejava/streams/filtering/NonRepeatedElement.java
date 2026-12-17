package com.codedecode.corejava.streams.filtering;

import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class NonRepeatedElement{
    public static void main(String[] args){
        // 1. Using Collectors.groupingBy() method to find first non-repeated character in a string
        String str = "ilovejavajavaisgreat";

        Character nonRepeatedChar=  str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new ,Collectors.counting()))
                .entrySet().stream()
                .filter(element -> element.getValue()==1L)
                .map(element -> element.getKey())
                .findFirst().orElse(null);
        System.out.printf("First non-repeated character in the string is: %s", nonRepeatedChar);
    }
}
