/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;


public class Pila {
    private LinkedList lista;

    public Pila() {
        lista = new LinkedList(false, false); // lista simple
    }

    public void push(Object data) {
        Node newNode = new Node(data);
        newNode.setNext(lista.getHead());
        lista.setHead(newNode);
    }

    public Object pop() {
        Node head = lista.getHead();
        if (head == null) return null;
        lista.setHead(head.getNext());
        return head.getData();
    }

    public Object peek() {
        Node head = lista.getHead();
        return (head != null) ? head.getData() : null;
    }

    public void display() {
        lista.display();
    }

    public boolean isEmpty() {
        return lista.getHead() == null;
    }
}
