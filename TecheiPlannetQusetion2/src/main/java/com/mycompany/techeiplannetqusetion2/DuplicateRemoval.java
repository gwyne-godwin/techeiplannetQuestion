/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.techeiplannetqusetion2;

import java.util.Arrays;

/**
 *
 * @author user
 */
public class DuplicateRemoval {
    
    static class Node {
        int value;
        Node next;
        Node(int value) { this.value = value; }
    }

    // Custom simple hash table for integers
    static class IntHashTable {
        private Node[] table;
        private int size;

        public IntHashTable(int capacity) {
            this.size = capacity;
            table = new Node[capacity];
        }

        private int hash(int value) {
            return (value & 0x7fffffff) % size;  // ensures positive index
        }

        public boolean exists(int value) {
            int index = hash(value);
            Node curr = table[index];

            while (curr != null) {
                if (curr.value == value)
                    return true;
                curr = curr.next;
            }
            return false;
        }

        public void insert(int value) {
            int index = hash(value);
            Node node = new Node(value);
            node.next = table[index];
            table[index] = node;
        }
    }

    public static int[][] removeDuplicates(int[][] input) {
        int[][] result = new int[input.length][];

        for (int i = 0; i < input.length; i++) {
            int[] row = input[i];
            int[] outputRow = Arrays.copyOf(row, row.length);

            // create a hashtable (size roughly double row length)
            IntHashTable table = new IntHashTable(row.length * 2 + 1);

            for (int j = 0; j < row.length; j++) {
                int value = row[j];

                if (table.exists(value)) {
                    // Duplicate found → replace with 0
                    outputRow[j] = 0;
                } else {
                    // First appearance
                    table.insert(value);
                }
            }

            result[i] = outputRow;
        }

        return result;
    }
    
}
