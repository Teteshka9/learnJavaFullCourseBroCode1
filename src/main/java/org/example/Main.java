package org.example;


import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        int randomNumber = ThreadLocalRandom.current().nextInt(100);
        System.out.println("this is the way to create random number: " + randomNumber);
        List<String> items = new ArrayList<>();

        items.add("Test");
        items.add("Task");
        items.add("turbo");
        items.add("watermelon");
        items.add("banana");

        System.out.println(items.indexOf("pear"));
        items.add(3, "orange");
        System.out.println(items);



        items.stream()
                .filter(i -> i.toLowerCase().startsWith("t"))
                .map(i -> capitalize(i))
                .forEach(System.out:: println);

        String likeNumber = "11223344556677889900";

        String result = likeNumber.chars()
                .mapToObj(c -> (char) c)
                .map(c -> {
                    if (c >= '0' && c <= '4') {
                        return "0";
                    } else {
                        return "1";
                    }
                })
                .collect(Collectors.joining());

        System.out.println(result);


        System.out.println(capitalize("hello world jlsajdfl , lsdjfla, jlsdjf la"));
    }

    public static String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
//        return str.substring(0, 1).toUpperCase() + str.substring(0,1).toUpperCase();

        StringBuilder result = new StringBuilder();
        boolean capitalizeNext = true;

        for (char c : str.toCharArray()) {
            if (Character.isWhitespace(c)) {
                capitalizeNext = true;
                result.append(c);
            } else if (capitalizeNext) {
                result.append(Character.toUpperCase(c));
                capitalizeNext = false;
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

}