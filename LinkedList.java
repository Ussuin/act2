/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

public class LinkedList {
    private Node head;
    private boolean isDouble;
    private boolean isCircular;

    public LinkedList(boolean isDouble, boolean isCircular) {
        this.head = null;
        this.isDouble = isDouble;
        this.isCircular = isCircular;
    }

    public void insert(Object data) {
        if (search(data)) {
            System.out.println("⚠️ El elemento ya existe en la lista. No se insertará duplicado.");
            return;
        }

        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            if (isCircular) {
                head.setNext(head);
                if (isDouble) head.setPrev(head);
            }
            return;
        }

        Node current = head;
        while (current.getNext() != null && (!isCircular || current.getNext() != head)) {
            current = current.getNext();
        }

        current.setNext(newNode);
        if (isDouble) newNode.setPrev(current);
        if (isCircular) {
            newNode.setNext(head);
            if (isDouble) head.setPrev(newNode);
        }
    }

    public boolean delete(Object data) {
        if (head == null) return false;

        Node current = head;
        Node previous = null;

        do {
            if (current != null && current.getData().equals(data)) {
                if (previous != null) {
                    previous.setNext(current.getNext());
                    if (isDouble && current.getNext() != null) {
                        current.getNext().setPrev(previous);
                    }
                } else {
                    head = current.getNext();
                    if (isCircular && head != null) {
                        Node tail = head;
                        while (tail.getNext() != current) {
                            tail = tail.getNext();
                        }
                        tail.setNext(head);
                        if (isDouble) head.setPrev(tail);
                    }
                }
                return true;
            }
            previous = current;
            current = current.getNext();
        } while (current != null && (!isCircular || current != head));

        return false;
    }

    public boolean search(Object data) {
        if (head == null) return false;

        Node current = head;
        do {
            if (current != null && current.getData().equals(data)) return true;
            current = current.getNext();
        } while (current != null && (!isCircular || current != head));

        return false;
    }

    public void display() {
        if (head == null) {
            System.out.println("[Lista vacía]");
            return;
        }

        Node current = head;
        System.out.println("Contenido de la lista:");
        do {
            System.out.println("→ " + current.getData());
            current = current.getNext();
        } while (current != null && (!isCircular || current != head));
    }

    public Node getHead() {
        return head;
    }

    public void setHead(Node newHead) {
        this.head = newHead;
    }
}
