

package com.mycompany.main;

import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Selecciona estructura: 1) Lista Enlazada 2) Pila 3) Cola");
        int estructura = Integer.parseInt(reader.readLine());

        switch (estructura) {
            case 1 -> ejecutarLista(reader);
            case 2 -> ejecutarPila(reader);
            case 3 -> ejecutarCola(reader);
            default -> System.out.println("Opción inválida.");
        }
    }

    public static void ejecutarLista(BufferedReader reader) throws IOException {
        System.out.println("Tipo de lista: 1) Simple 2) Doble 3) Circular");
        int tipo = Integer.parseInt(reader.readLine());
        LinkedList lista = new LinkedList(tipo == 2, tipo == 3);
        ObjectStore store = new ObjectStore(100);

        while (true) {
            System.out.println("\nOperaciones: 1) Insertar 2) Eliminar 3) Buscar 4) Mostrar 5) Salir");
            int op = Integer.parseInt(reader.readLine());
            if (op == 5) break;

            Object dato = null;

            if (op == 1) {
                System.out.println("Tipo de dato: 1) Entero 2) Cadena 3) Arreglo 4) Usuario");
                int tipoDato = Integer.parseInt(reader.readLine());
                dato = DataTypeExamples.createExample(tipoDato);
                if (store.add(dato)) lista.insert(dato);
                else System.out.println("⚠️ Ya existe.");
            } else if (op == 2 || op == 3) {
                if (store.getSize() == 0) {
                    System.out.println("⚠️ No hay elementos.");
                    continue;
                }
                store.listItems();
                System.out.print("Índice: ");
                int i = Integer.parseInt(reader.readLine());
                dato = store.get(i);
                if (dato == null) continue;
                if (op == 2) System.out.println(lista.delete(dato) ? "Eliminado" : "No encontrado");
                else System.out.println(lista.search(dato) ? "Encontrado" : "No encontrado");
            } else if (op == 4) {
                lista.display();
            }
        }
    }

    public static void ejecutarPila(BufferedReader reader) throws IOException {
        Pila pila = new Pila();
        while (true) {
            System.out.println("\nPila: 1) Push 2) Pop 3) Peek 4) Mostrar 5) Salir");
            int op = Integer.parseInt(reader.readLine());
            if (op == 5) break;

            switch (op) {
                case 1 -> pila.push(DataTypeExamples.createExample(1));
                case 2 -> System.out.println("Pop: " + pila.pop());
                case 3 -> System.out.println("Tope: " + pila.peek());
                case 4 -> pila.display();
            }
        }
    }

    public static void ejecutarCola(BufferedReader reader) throws IOException {
        Cola cola = new Cola();
        while (true) {
            System.out.println("\nCola: 1) Enqueue 2) Dequeue 3) Peek 4) Mostrar 5) Salir");
            int op = Integer.parseInt(reader.readLine());
            if (op == 5) break;

            switch (op) {
                case 1 -> cola.enqueue(DataTypeExamples.createExample(1));
                case 2 -> System.out.println("Dequeue: " + cola.dequeue());
                case 3 -> System.out.println("Frente: " + cola.peek());
                case 4 -> cola.display();
            }
        }
    }
}



