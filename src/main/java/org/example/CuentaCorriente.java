package org.example;
/*
* Autor: Alexis González
* Fecha: 23/10/2025
* Descripcion: Esta clase denominado Cuenta corriente modela una cuenta bancaria que es una subcalse
* de cuenta. Tiene un nuevo atributo: sobregiro*/
public class CuentaCorriente extends Cuenta {
    /* Atributo que representa el valor de sobregiro (overdraft) */
    float sobregiro;

    /*
     * Constructor de la clase CuentaCorriente
     * @param saldo Parámetro que define el saldo de la cuenta corriente
     * @param tasa Parámetro que define la tasa anual de intereses de la cuenta corriente
     */
    public CuentaCorriente(float saldo, float tasa) {
        super(saldo, tasa);
        sobregiro = 0;
    }

    /*
     * Método que recibe una cantidad de dinero a retirar y actualiza el saldo o sobregiro
     * @param cantidad Parámetro que define la cantidad a retirar de la cuenta corriente
     */
    public void retirar(float cantidad) {
        float resultado = saldo - cantidad;
        if (resultado < 0) {
            sobregiro += Math.abs(resultado); // Increase overdraft by shortfall
            saldo = 0; // Set balance to 0
            numeroRetiros++; // Increment withdrawal count
        } else {
            super.retirar(cantidad); // Use parent class's withdraw method
        }
    }

    /*
     * Método que recibe una cantidad de dinero a depositar y actualiza el saldo o sobregiro
     * @param cantidad Parámetro que define la cantidad a depositar en la cuenta corriente
     */
    public void depositar(float cantidad) {
        if (sobregiro > 0) {
            float residuo = sobregiro - cantidad;
            if (residuo > 0) {
                sobregiro = residuo; // Reduce overdraft, no change to saldo
            } else {
                sobregiro = 0; // Clear overdraft
                saldo = -residuo; // Add remaining amount to saldo
            }
            numeroDepositos++; // Increment deposit count
        } else {
            super.depositar(cantidad); // Use parent class's deposit method
        }
    }

    /*
     * Método que muestra en pantalla los datos de una cuenta corriente
     */
    public void imprimir() {
        System.out.println("Saldo: $" + saldo);
        System.out.println("Cargo Mensual: $" + comisionMensual);
        System.out.println("Número de transacciones: " + (numeroDepositos + numeroRetiros));
        System.out.println("Valor de sobregiro: $" + sobregiro);
        System.out.println();
    }
}
