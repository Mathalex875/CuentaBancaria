package org.example;
/*
 * Nombre: Alexis Gonzalez
 * Fecha: 23/10/2025
 * */
public class Cuenta {
    protected float saldo;
    protected float tasaAnual;
    protected float comisionMensual;
    protected int numeroDepositos;
    protected int numeroRetiros;

    public Cuenta(float saldo, float tasa) {
        this.saldo = saldo;
        this.tasaAnual = tasa;
        this.comisionMensual = 0;
        this.numeroDepositos = 0;
        this.numeroRetiros = 0;
    }

    public void depositar(float cantidad) {
        saldo += cantidad;
        numeroDepositos++;
    }

    public void retirar(float cantidad) {
        if (saldo >= cantidad) {
            saldo -= cantidad;
            numeroRetiros++;
        }
    }

    public void extractoMensual() {
        // Assuming monthly interest is tasaAnual/12 and applied to saldo
        float interesMensual = saldo * (tasaAnual / 12);
        saldo += interesMensual;
        saldo -= comisionMensual;
    }
 }