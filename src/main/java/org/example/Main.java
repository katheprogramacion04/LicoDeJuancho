package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner LeerTeclado= new Scanner(System.in);
        String verde="\u001B[32m";
        System.out.println(verde+"Licorera donde Junacho");


        System.out.println("1. 🍸 Coctel Bloody Mary ----> 38000");
        System.out.println("2.🍸  Coctel Mimosa ----> 25000");
        System.out.println("3. 🍸 Coctel Mojito ----> 35000");
        System.out.println("4. 🍸 Coctel de biche----> 24000");
        System.out.println("5. 🍸 Coctel de flores ----> 28000");
        System.out.println("6. 🍸Coctel cucaracho ----> 30000");
        System.out.println("7. 🍸 Coctel Paisa ----> 18000");
        System.out.println("8. 🍸 Coctel Refajo Colombiano----> 20000");

        System.out.println("Bienvenido... queremos conocerte");
        String nombreCliente;
        String nombreAcompañante;
        String telefonoCliente;


        System.out.println("Cual es su nombre:  👧🧑");
        nombreCliente=LeerTeclado.nextLine();
        System.out.println("Como se llama tu acompañante:  ");
        nombreAcompañante=LeerTeclado.nextLine();
        System.out.println("Cual es tu telefono:  ");
        telefonoCliente=LeerTeclado.nextLine();

        System.out.println("Tus datos recogidos:   ");
        System.out.println("Su nombre es:  "+nombreCliente);
        System.out.println("Su acompañante es:  "+nombreAcompañante);
        System.out.println("Su telefono es:   "+telefonoCliente);

        System.out.println("Registrando tu orden:   ");
        Integer opcionMenu=100;
        Integer cantidadPedidaCliente=100;
        Integer cantidadPedidaAcompañante=100;

        while (opcionMenu !=9){
            System.out.println("que coctel quieres");
            opcionMenu=LeerTeclado.nextInt();

            //Evaluando el pedido
            if (opcionMenu==1){
                System.out.println("Elegiste Bloody Mry");
                System.out.println("cuantos cocteles lleva el pedido? ");
                cantidadPedidaCliente=LeerTeclado.nextInt();
                System.out.println("El cliente pidio "+cantidadPedidaCliente);

            } else if (opcionMenu==2) {
                System.out.println("Elegiste Mimosa");
                System.out.println("cuantos cocteles lleva el pedido? ");
                cantidadPedidaAcompañante=LeerTeclado.nextInt();
                System.out.println("El cliente pidio "+cantidadPedidaAcompañante);
            }else{

            }

        }

    }
}