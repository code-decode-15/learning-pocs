package com.codedecode.corejava.streams.filtering;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RemoveDuplicateCharFromString{

    public static void main(String[] args){

        //1. Using HashSet to find duplicate characters in a string
        HashSet<Character> set = new HashSet<>();
        String str = "ashusharma";
       final Set<Character> collect = str.chars().mapToObj(c -> (char) c)
                .filter(a -> !set.add(a))
                .collect(Collectors.toSet());
        System.out.printf("Hasset is: %s\n", set);
        System.out.println("Duplicate characters in the string are: " + collect);
        /*final List<Character> list = str.chars().mapToObj(c -> (char) c)
                .filter(a -> !set.add(a))
                .collect(Collectors.toList());
        System.out.printf("Duplicate characters in the string are: %s", list);
        //Duplicate characters in the string are: [s, h, a, a]*/

        // 2. using Collectors.groupingBy() method to find duplicate characters in a string
        final List<Character> collect1 = str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .map(entry -> entry.getKey())
                .collect(Collectors.toList());
        System.out.println("Duplicate characters using Collectors.groupingBy() method in the string are: " + collect1);

      //3. Using Collectors.groupingBy() method to find duplicate characters in a string with count
        str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().forEach(entry -> {
                    if(entry.getValue() > 1){
                        System.out.println("Duplicate character: " + entry.getKey() + " Count: " + entry.getValue());
                    }
                });
    }
}
