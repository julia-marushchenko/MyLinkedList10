package com.mycollections;

import java.util.Objects;

/**
 *  MyLinkedList class to store double numbers.
 */
public class MyLinkedList {

    // Array to store Node objects.
    Node[] nodes = new Node[35];

    // Adding element to MyLinkedList.
    public void add(double number) {

        // Extending storage with 20 new slots.
        if (nodes[nodes.length - 1] != null) {

            // Creating new array.
            Node[] nodesExtended = new Node[nodes.length + 20];

            // Copping all values to new array.
            for (int i = 0; i < nodes.length; i++) {
                nodesExtended[i] = nodes[i];
            }

            // Recovering array nodes with new space.
            nodes = new Node[nodesExtended.length];
            for (int i = 0; i < nodes.length; i++) {
                // Copping all values to old array.
                nodes[i] = nodesExtended[i];
            }
        }

        // Iterating through array nodes.
        for (int i = 0; i < nodes.length; i++) {

            // If not empty.
            if (nodes[0] == null) {
                Node newNode = new Node(number);
                newNode.index = 0;
                nodes[0] = newNode;
                break;
            } else {
                if (nodes[i] == null) {
                    Node newNode = new Node(number);
                    newNode.index = nodes[i - 1].index + 1;
                    newNode.nextNode = nodes[i - 1];
                    nodes[i] = newNode;
                    break;
                }
            }
        }
    }

    // Removing Element from MyLinkedList with given value.
    public boolean remove(double number){

        boolean flag = false;

        // If is empty.
        if (nodes[0] == null) {
            System.out.println("MyLinkedList is empty.");
            return flag;
        } else {
            // Iterating through array nodes and checking values.
            for (int i = 0; i < nodes.length - 1; i++) {

                if(nodes[i] != null && nodes[i].number == number) {

                    // Removing element.
                    for (int j = i; j < nodes.length - 2; j++) {
                            Node n = nodes[j + 1];
                            if(n != null){
                                n.index = nodes[j + 1].index - 1;
                                nodes[j + 1] = null;
                                nodes[j] = n;
                            } else {
                                nodes[j] = null;
                                break;
                            }
                    }
                }
            }
        }

        return flag;
    }



    // Showing all elements of MyLinkedList.
    public void display() {

        // Iterating through array nodes.
        for (int i = nodes.length - 1; i > -1; i--) {

            // If not empty.
            if(nodes[i] != null) {
                System.out.println("{" + nodes[i] + "}");
            }
        }
    }
}


/**
 *  Node class.
 */
class Node {

    // Fields of MyLinkedList class.
    int index;
    double number;
    Node nextNode;

    // Constructor of MyLinkedList class with one parameters.
    public Node(double number) {
        this.number = number;
        this.nextNode = null;
        index++;
    }

    // Constructor of MyLinkedList class with two parameters.
    public Node(double number, Node nextNode) {
        this.number = number;
        this.nextNode = nextNode;
        index++;
    }

    // Equals() and hashCode() methods.
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Node node = (Node) o;
        return Double.compare(number, node.number) == 0 && Objects.equals(nextNode, node.nextNode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number, nextNode);
    }

    // ToString() method to visualize Node.
    @Override
    public String toString() {
        return "Index = " + index +
                ", value = " + number;
    }
}
