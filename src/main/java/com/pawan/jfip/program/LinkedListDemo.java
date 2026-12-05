package com.pawan.jfip.program;

import java.util.LinkedList;

public class LinkedListDemo {

    public static void main(String[] args) {

        // Create an empty LinkedList
        LinkedList l1 = new LinkedList();

        // Add elements at the end of the LinkedList
        l1.add("ashokit");
        l1.add(40);
        l1.add(null);
        l1.add("ashokit");   // Duplicate values are allowed

        // Print the LinkedList
        System.out.println(l1);
        // Output: [ashokit, 40, null, ashokit]

        // Add "java" at index 0
        l1.add(0, "java");

        // Print the updated LinkedList
        System.out.println(l1);
        // Output: [java, ashokit, 40, null, ashokit]

        // Replace the element at index 0 with "oracle"
        l1.set(0, "oracle");

        // Print the updated LinkedList
        System.out.println(l1);
        // Output: [oracle, ashokit, 40, null, ashokit]

        // Remove the last element
        l1.removeLast();

        // Print the updated LinkedList
        System.out.println(l1);
        // Output: [oracle, ashokit, 40, null]

        // Add "ashok" at the beginning of the LinkedList
        l1.addFirst("ashok");

        // Print the final LinkedList
        System.out.println(l1);
        // Output: [ashok, oracle, ashokit, 40, null]
    }
}