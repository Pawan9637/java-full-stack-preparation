package com.pawan.jfip.program;

import java.util.*;

public class CollectionMethodsDemo {

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        // 1) add(Object obj)
        list.add("Java");
        list.add("Python");
        list.add("Spring");
        System.out.println("1. add(Object): " + list);
        // [Java, Python, Spring]

        // 2) add(int index, Object obj)
        list.add(1, "C++");
        System.out.println("2. add(index, Object): " + list);
        // [Java, C++, Python, Spring]

        // 3) addAll(Collection c)
        ArrayList<String> list2 = new ArrayList<>();
        list2.add("SQL");
        list2.add("Angular");

        list.addAll(list2);
        System.out.println("3. addAll(): " + list);
        // [Java, C++, Python, Spring, SQL, Angular]

        // 4) remove(Object obj)
        list.remove("Python");
        System.out.println("4. remove(Object): " + list);
        // [Java, C++, Spring, SQL, Angular]

        // 5) remove(int index)
        list.remove(1);
        System.out.println("5. remove(index): " + list);
        // [Java, Spring, SQL, Angular]

        // 6) get(int index)
        System.out.println("6. get(2): " + list.get(2));
        // SQL

        // 7) contains(Object obj)
        System.out.println("7. contains(\"Java\"): " + list.contains("Java"));
        // true

        // 8) clear()
        ArrayList<String> temp = new ArrayList<>(list);
        temp.clear();
        System.out.println("8. clear(): " + temp);
        // []

        // 9) isEmpty()
        System.out.println("9. isEmpty(): " + temp.isEmpty());
        // true

        // 10) retainAll(Collection c)
        ArrayList<String> a = new ArrayList<>();
        a.add("Java");
        a.add("Spring");
        a.add("SQL");

        ArrayList<String> b = new ArrayList<>();
        b.add("Java");
        b.add("Angular");
        b.add("SQL");

        a.retainAll(b);
        System.out.println("10. retainAll(): " + a);
        // [Java, SQL]

        // 11) indexOf(Object obj)
        ArrayList<String> names = new ArrayList<>();
        names.add("A");
        names.add("B");
        names.add("A");
        names.add("C");

        System.out.println("11. indexOf(\"A\"): " + names.indexOf("A"));
        // 0

        // 12) lastIndexOf(Object obj)
        System.out.println("12. lastIndexOf(\"A\"): " + names.lastIndexOf("A"));
        // 2

        // 13) set(int index, Object obj)
        names.set(1, "Java");
        System.out.println("13. set(): " + names);
        // [A, Java, A, C]

        // 14) iterator()
        System.out.print("14. iterator(): ");
        Iterator<String> it = names.iterator();

        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // Output: A Java A C

        // 15) listIterator()
        System.out.print("15. listIterator() Forward: ");

        ListIterator<String> litr = names.listIterator();

        while (litr.hasNext()) {
            System.out.print(litr.next() + " ");
        }

        System.out.println();

        System.out.print("15. listIterator() Backward: ");

        while (litr.hasPrevious()) {
            System.out.print(litr.previous() + " ");
        }

        // Output:
        // Forward : A Java A C
        // Backward: C A Java A
    }
}