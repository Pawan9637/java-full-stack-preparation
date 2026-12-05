package com.pawan.jfip.program;

import java.util.ArrayList;

public class ArrayListDemo {

    public static void main(String[] args) {

        ArrayList list = new ArrayList();

        list.add("hello");
        list.add(123);
        list.add(12.3);

        System.out.println(list); //[hello, 123, 12.3]

        list.remove(1);

        System.out.println(list); //[hello, 12.3]

        list.add("hello");
        list.add("world");

        System.out.println(list); //[hello, 12.3, hello, world]
    }
}
