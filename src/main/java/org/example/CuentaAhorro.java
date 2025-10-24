package org.example;
/*
* Autor = Alexis González
* Fecha: 23/10/2025
* Descripcion esta clase denominada CuentaAhorro model una cuenta de ahorros
* que es una subclase de cuenta. Tiene un nuevo actributo activa*/

public class CuentaAhorro extends Cuenta{
    /* Atributo que identifica si una cuenta está activa,
     * lo está si su saldo es superior a 10 dólares */
    private Boolean activa;

    /*
     * Constructor de la cuenta de ahorros
     * @param saldo Parámetro que define el saldo de la cuenta de ahorros
     * @param tasa Parámetro que define la tasa anual de interés de la cuenta de ahorro
     */
    public CuentaAhorro(float saldo, float tasa) {
        super(saldo, tasa);
        activa = saldo >= 10;
    }

    /*
     * Método que recibe una cantidad de dinero a consignar o depositar y actualiza
     * el saldo de la cuenta
     * @param cantidad Parámetro que define la cantidad a depositar en una cuenta de ahorros
     */
    public void depositar(float cantidad) {
        if (activa) {
            super.depositar(cantidad);
        }
    }

    /*
     * Método que recibe una cantidad de dinero a retirar y actualiza el saldo de la cuenta
     * @param cantidad Parámetro que define la cantidad a retirar de una cuenta de ahorros
     */
    public void retirar(float cantidad) {
        if (activa) {
            super.retirar(cantidad);
        }
    }

    /*
     * Método que genera el extracto mensual de una cuenta de ahorros
     */
    public void extractoMensual() {
        if (numeroRetiros > 4) {
            comisionMensual += (numeroRetiros - 4) * 1;
        }
        super.extractoMensual();
        if (saldo < 10) {
            activa = false;
        }
    }

    /*
     * Método que muestra en pantalla los datos de una cuenta de ahorros
     */
    public void imprimir() {
        System.out.println("Saldo: $" + saldo);
        System.out.println("Comisión Mensual: $" + comisionMensual);
        System.out.println("Número de transacciones: " + (numeroDepositos + numeroRetiros));
        System.out.println();
    }
}
