package app;

public class CuentaBancaria {

    private String nombreTitular;
    private String apellidoTitular;
    private String numeroCuenta;
    private String tipoCuenta;
    private double saldo;

    public CuentaBancaria(String nombreTitular, String apellidoTitular, String numeroCuenta, String tipoCuenta) {
        this.nombreTitular = nombreTitular;
        this.apellidoTitular = apellidoTitular;
        this.numeroCuenta = numeroCuenta;
        this.tipoCuenta = tipoCuenta;
        this.saldo = 50000;
    }


    public double aplicarGMF(double valorTransaccion){
        return (valorTransaccion * 0.004);
    }

    public double consultarSaldo(){
        return saldo;
    }

    public void consigar(double monto){
        if (monto > 0){
            saldo += monto;
            System.out.println("💲Consignacion Exitosa.");
        }else {
            System.out.println("❌Error: El monto debe ser mayor a cero");
        }
    }

    public boolean retirar(double monto){
        if (monto <=0){
            System.out.println("❌Error: el monto debe ser mayor a cero");
            return false;
        }
        if (monto > saldo) {
            System.out.println("❌Error: saldo insuficiente");
            return false;
        }

        saldo -= monto + aplicarGMF(monto);
        System.out.println("Retiro exitoso. Saldo restante:" + (saldo + "\nGMF aplicado: " + (aplicarGMF(monto))));
        return true;
    }

    public void transferir(CuentaBancaria destino,double monto){
        System.out.println("Transfiriendo monto...");

        if (this.retirar(monto)){
            destino.consigar(monto);
            System.out.println("✔Transferencia exitosa.");
        }else {
            System.out.println("❌Tranferencia fallida.");
        }
    }

    public boolean compararSaldos(CuentaBancaria cuenta2){
        return this.saldo >= cuenta2.saldo;
    }

    public String toString() {
        return "\n=== Cuenta Bancaria ===\n" +
                "Titular: " + nombreTitular + " " + apellidoTitular + "\n" +
                "Número de cuenta: " + numeroCuenta + "\n" +
                "Tipo de cuenta: " + tipoCuenta + "\n" +
                "Saldo: " + saldo;
    }
}


