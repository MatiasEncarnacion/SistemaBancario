package edu.unl.cc.cuentabancaria;

public class CuentaBancaria {
    private String numeroCuenta;
    private String nombre;
    private String datos;
    private float saldo;
    private String historial = "";

    public CuentaBancaria(String numeroCuenta, String nombre, float saldo) {
        this.numeroCuenta = numeroCuenta;
        this.nombre = nombre;
        this.saldo = saldo;
    }

    public void validarSaldo(){
        if(this.saldo<0){
            throw new RuntimeException("Saldo insuficiente");
        }
    }

    public float depositar(float dinero){
        System.out.println("Saldo actual: " + this.saldo);
        System.out.println("Depositando: "+dinero);
        setSaldo(this.saldo+dinero);
        validarSaldo();
        setHistorial("+"+String.valueOf(dinero));
        return saldo;
    }

    public float retirar(float dinero){
        System.out.println("Saldo actual: " + this.saldo);
        System.out.println("Retirando: "+dinero);
        setSaldo(this.saldo-dinero);
        validarSaldo();
        setHistorial("-"+String.valueOf(dinero));
        return saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getDatos() {
        String datos = "Nombre del usuario: "+getNombre()+"\nNumero de Cuenta: "+getNumeroCuenta()+"\nSaldo actual: "+ getSaldo();
        return datos;
    }

    public void setDatos(String datos) {
        this.datos = datos;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getHistorial() {
        return historial;
    }

    public void setHistorial(String transaccion) {
        if(transaccion.contains("-")){
            historial += "Retirado:  "+transaccion+"\n";
        } else {
            historial += "Depositado: "+transaccion+"\n";
        }
        this.historial = historial;
    }
}
