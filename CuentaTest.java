package com.cuenta;

import com.cuenta.Cuenta;

public class CuentaTest {

    public static void main(String[] args) {

        Cuenta cuenta1 = new Cuenta("03476");
        cuenta1.setSaldo(675);

        Cuenta cuenta2 = new Cuenta("03476", "C", 98);

        Cuenta cuenta3 = new Cuenta("03476");
        cuenta3.setTipo("C");

        System.out.println("-------- Valores Iniciales ---------");

        cuenta1.imprimir();
        cuenta2.imprimir();
        cuenta3.imprimir();

        cuenta1.setSaldo(1000);
        cuenta1.setTipo("B");

        cuenta2.setSaldo(2500);
        cuenta2.setTipo("A");

        cuenta3.setSaldo(500);
        cuenta3.setTipo("B");

        System.out.println();
        System.out.println("-------- Valores Modificados ---------");

        cuenta1.imprimir();
        cuenta2.imprimir();
        cuenta3.imprimir();

        Cuenta cuenta4 = new Cuenta("10001", "A", 1500);
        Cuenta cuenta5 = new Cuenta("10002", "B", 3000);
        Cuenta cuenta6 = new Cuenta("10003", "C", 750);

        System.out.println();
        System.out.println("-------- Cuentas Adicionales ---------");

        cuenta4.imprimir();
        cuenta5.imprimir();
        cuenta6.imprimir();

        System.out.println();
        System.out.println("-------- Mi Estilo ---------");

        cuenta4.imprimirConMiEstilo();
    }
}