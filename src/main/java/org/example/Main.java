package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collector;

public class Main {
    public static void main(String[] args) {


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



    }

    public static String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }
}