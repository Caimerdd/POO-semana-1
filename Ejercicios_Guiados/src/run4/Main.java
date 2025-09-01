package run4;

import models.Cuenta;

public class Main
{
    public static void main(String[] args) {
        Cuenta cuenta = new Cuenta("Rafa", (double)500.0F);
        cuenta.mostrarInfo();
        cuenta.depositar((double)7000.0F);
        cuenta.retirar((double)2500.0F);
        cuenta.retirar((double)900.0F);
        cuenta.mostrarInfo();
    }
}
