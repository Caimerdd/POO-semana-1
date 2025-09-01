package models;

public class Cuenta
{
    private String titular;
    private double saldo;

    public Cuenta(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double cantidad) {
        if (cantidad > (double)0.0F) {
            this.saldo += cantidad;
            System.out.println("Depósito exitoso. Nuevo saldo: " + this.saldo);
        } else {
            System.out.println("La cantidad a depositar debe ser positiva.");
        }

    }

    public void retirar(double cantidad) {
        if (cantidad > (double)0.0F && cantidad <= this.saldo) {
            this.saldo -= cantidad;
            System.out.println("Retiro exitoso. Nuevo saldo: " + this.saldo);
        } else {
            System.out.println("Fondos insuficientes o cantidad inválida.");
        }

    }

    public void mostrarInfo() {
        System.out.println("Titular: " + this.titular);
        System.out.println("Saldo: " + this.saldo);
    }

}
