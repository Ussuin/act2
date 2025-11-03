/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

public class ObjectStore {
    private Object[] items;
    private int size;

    public ObjectStore(int capacity) {
        items = new Object[capacity];
        size = 0;
    }

    public boolean add(Object obj) {
        if (contains(obj)) return false;
        if (size >= items.length) return false;
        items[size++] = obj;
        return true;
    }

    public boolean contains(Object obj) {
        for (int i = 0; i < size; i++) {
            if (items[i].equals(obj)) return true;
        }
        return false;
    }

    public Object get(int index) {
        if (index < 0 || index >= size) return null;
        return items[index];
    }

    public int getSize() {
        return size;
    }

    public void listItems() {
        for (int i = 0; i < size; i++) {
            System.out.println(i + ") " + items[i]);
        }
    }
}
