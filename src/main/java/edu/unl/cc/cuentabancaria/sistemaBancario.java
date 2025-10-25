package edu.unl.cc.cuentabancaria;

import java.util.Random;
import java.util.Scanner;

public class sistemaBancario {

    CuentaBancaria cuentabancaria;

    public static String nrobancario(){
        Random aleatorio = new Random();
        String nro="";
        for (int j = 0;j<=9;j++) {
            int numero = aleatorio.nextInt(9);
            nro += String.valueOf(numero);
        }
        return nro;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Bienvenido al Sistema Bancario");
        System.out.println("Ingrese su nombre completo");
        String nombre = sc.nextLine();
        String nrobancario = nrobancario();
        float saldoinicial = 500;
        CuentaBancaria cuentade = new CuentaBancaria(nrobancario, nombre,  saldoinicial);
        float transaccion = 0.0F;
        boolean acceso = true;
        System.out.println("Bienvenido "+nombre);
        while(acceso == true){
            System.out.println("Que accion deseas realizar?");
            System.out.println("1. Realizar un deposito");
            System.out.println("2. Realizar un retiro");
            System.out.println("3. Consultar datos de la cuenta");
            System.out.println("4. Obtener historial de la cuenta");
            System.out.println("5. Salir");
            switch(sc.nextInt()){
                case 1:
                    System.out.println("Ingrese el monto a depositar");
                    transaccion = sc.nextFloat();
                    float saldoactual =cuentade.depositar(transaccion);
                    System.out.println("Su saldo luego de la transferencia es de: "+saldoactual);
                    break;
                    case 2:
                        System.out.println("Ingrese el monto a retirar");
                        transaccion = sc.nextFloat();
                        float saldoretirado =cuentade.retirar(transaccion);
                        System.out.println("Su saldo luego de la transferencia es de: "+saldoretirado);
                        break;
                        case 3:
                            System.out.println(cuentade.getDatos());
                            break;
                            case 4:
                                System.out.println(cuentade.getHistorial());
                                break;
                                case 5:
                                    System.out.println("Ten un buen dia "+nombre);
                                    acceso = false;
                                    break;
            }
        }
        }
    }
