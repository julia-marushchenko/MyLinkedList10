/**
 *  Java program to create and display LinkedList.
 */

package com.mycollections;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

       // Creating MyLinkedList instance.
        MyLinkedList mll = new MyLinkedList();

        // Remove from empty array.
        mll.remove(8);

        // Adding elements.
        mll.add(2.8);
        mll.add(4.9);
        mll.add(2.7);
        mll.add(9.0);
        mll.add(1.0);

        // Printing mll values to console.
        mll.display();

        System.out.println("Without last");

        // Remove last element.
        mll.remove(1.0);

        // Printing mll values to console.
        mll.display();

        // Removing element 4.9.
        mll.remove(4.9);

        System.out.println("Without 4.9");

        // Printing mll values to console.
        mll.display();




    }
}