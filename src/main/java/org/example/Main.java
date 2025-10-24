package org.example;
/*
* Nombre: Alexis Gonzalez
* Fecha: 23/10/2025
* */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("=== Creación de Cuenta Corriente ===");
        System.out.print("Ingrese el saldo inicial: $");
        float saldo = Float.parseFloat(br.readLine());
        System.out.print("Ingrese la tasa de interés anual (%): ");
        float tasa = Float.parseFloat(br.readLine());

        CuentaCorriente cuenta = new CuentaCorriente(saldo, tasa);
        int opcion;

        do {
            System.out.println("\n=== Menú de Cuenta Corriente ===");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Generar extracto mensual");
            System.out.println("5. Mostrar información de la cuenta");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = Integer.parseInt(br.readLine());

            switch (opcion) {
                case 1:
                    System.out.println("Saldo actual: $" + cuenta.saldo);
                    break;
                case 2:
                    System.out.print("Ingrese el valor a depositar: $");
                    float cantidadDepositar = Float.parseFloat(br.readLine());
                    cuenta.depositar(cantidadDepositar);
                    System.out.println("Depósito realizado con éxito.");
                    break;
                case 3:
                    System.out.print("Ingrese el valor a retirar: $");
                    float cantidadRetirar = Float.parseFloat(br.readLine());
                    cuenta.retirar(cantidadRetirar);
                    System.out.println("Retiro realizado con éxito.");
                    break;
                case 4:
                    cuenta.extractoMensual();
                    System.out.println("Extracto mensual generado.");
                    break;
                case 5:
                    cuenta.imprimir();
                    break;
                case 6:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        } while (opcion != 6);

        br.close();
    }
}