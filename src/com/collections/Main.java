// Java program to use java.util.Iterator

package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Main class
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        // Creating ArrayList
        List<String> list = new ArrayList<>();

        // Adding elements to list
        list.add("Volvo");
        list.add("Audi");
        list.add("BMW");
        list.add("VW");

        // Creating Iterator
        Iterator<String> it = list.iterator();

        // Printing elements of list to console
        for (int index = 0; index < list.size(); index++) {
            if (it.hasNext()){
                System.out.println(it.next());
            }
        }

    }
}