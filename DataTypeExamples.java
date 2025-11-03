/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;



public class DataTypeExamples {
    public static Object createExample(int option) {
        switch (option) {
            case 1: return 42;
            case 2: return "hola";
            case 3: return new String[] {"uno", "dos"};
            case 4: return new Usuario("Emanuel", "Emanuel@email.com");
            default: return null;
        }
    }
}
