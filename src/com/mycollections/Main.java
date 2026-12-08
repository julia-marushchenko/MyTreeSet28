/**
 *  Java program to create, update, and clear numbers at sorted collection.
 */

package com.mycollections;

import java.util.Set;
import java.util.TreeSet;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Create.
        Set<Integer> myNumbers = new TreeSet<>();

        // Add.
        myNumbers.add(7);
        myNumbers.add(4);
        myNumbers.add(3);
        myNumbers.add(2);
        myNumbers.add(1);
        myNumbers.add(5);
        myNumbers.add(6);

        // Display.
        System.out.println(myNumbers); // Output: [1, 2, 3, 4, 5, 6, 7]

        // Update.
        myNumbers.add(8);

        // Display.
        System.out.println(myNumbers); // Output: [1, 2, 3, 4, 5, 6, 7, 8]

        // Clear.
        myNumbers.clear();

    }
}