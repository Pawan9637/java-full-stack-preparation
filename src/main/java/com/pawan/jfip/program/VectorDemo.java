package com.pawan.jfip.program;

import java.util.Vector;

public class VectorDemo {

    public static void main(String[] args) {

        // Create an empty Vector
        Vector<String> v = new Vector<>();

        // Add elements into Vector
        v.add("sachin");
        v.add(new String("sehwagh"));
        v.add("kohli");
        v.add("dhoni");
        v.add("suresh");

        // Print all elements
        System.out.println(v);
        // Output:
        // [sachin, sehwagh, kohli, dhoni, suresh]

        // Print total number of elements
        System.out.println(v.size());
        // Output:
        // 5
    }
}
