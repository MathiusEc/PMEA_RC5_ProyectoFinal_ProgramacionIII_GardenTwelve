package com.gardentwelve.app;

import com.gardentwelve.model.*;
import com.gardentwelve.model.estructuras.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cola cola = new Cola();
        Pila pila = new Pila();
        Mapa mapa = new Mapa();
        ListaClientes lista = new ListaClientes();

        while (true) {
            System.out.println("\n===== GARDEN TWELVE - PRUEBA =====");
            System.out.println("1. Encolar envio (FIFO)");
            System.out.println("2. Desencolar envio");
            System.out.println("3. Apilar intento fallido (LIFO)");
            System.out.println("4. Desapilar intento fallido");
            System.out.println("5. Registrar paquete (HashMap)");
            System.out.println("6. Buscar paquete por guia");
            System.out.println("7. Registrar cliente (HashMap+ArrayList)");
            System.out.println("8. Buscar cliente por cedula");
            System.out.println("9. Listar todos los clientes");
            System.out.println("0. Salir");
            System.out.print(">> ");
            int op = sc.nextInt(); sc.nextLine();

            switch (op) {
                case 1:
                    System.out.print("Destino: ");
                    String dest = sc.nextLine();
                    Cliente c = new Cliente("9999999999", "Test", "Test", "t@t.com", "0000");
                    Envio e = new Envio(c, dest, 1.5);
                    cola.encolar(e);
                    System.out.println("Encolado: " + e.getCodigoGuia() + " -> " + dest);
                    break;
                case 2:
                    Envio sacado = cola.desencolar();
                    if (sacado != null) System.out.println("Desencolado: " + sacado.getCodigoGuia());
                    else System.out.println("Cola vacia");
                    break;
                case 3:
                    System.out.print("Motivo: ");
                    String mot = sc.nextLine();
                    pila.apilar(new IntentoFallido("GT-000", mot, "Prueba"));
                    System.out.println("Apilado: " + mot);
                    break;
                case 4:
                    try {
                        IntentoFallido f = pila.desapilar();
                        System.out.println("Desapilado: " + f.getMotivo());
                    } catch (Exception ex) {
                        System.out.println("Pila vacia");
                    }
                    break;
                case 5:
                    System.out.print("Codigo guia: ");
                    String guia = sc.nextLine();
                    mapa.registrar(guia, new Paquete(guia, "Test", 2.0, "Normal"));
                    System.out.println("Paquete registrado");
                    break;
                case 6:
                    System.out.print("Codigo guia: ");
                    String bus = sc.nextLine();
                    Paquete p = mapa.buscar(bus);
                    if (p != null) System.out.println("Encontrado: " + p.getDescripcion());
                    else System.out.println("No existe");
                    break;
                case 7:
                    System.out.print("Cedula: ");
                    String ced = sc.nextLine();
                    System.out.print("Nombre: ");
                    String nom = sc.nextLine();
                    lista.registrarCliente(new Cliente(ced, nom, "Apellido", "a@a.com", "000"));
                    System.out.println("Cliente registrado");
                    break;
                case 8:
                    System.out.print("Cedula: ");
                    String cedBus = sc.nextLine();
                    Cliente cli = lista.buscarPorCedula(cedBus);
                    if (cli != null) System.out.println("Cliente: " + cli.getNombre() + " " + cli.getApellido());
                    else System.out.println("No encontrado");
                    break;
                case 9:
                    System.out.println("Clientes:");
                    for (Cliente x : lista.listarClientes()) {
                        System.out.println("  " + x.getCedula() + " - " + x.getNombre());
                    }
                    break;
                case 0: return;
            }
        }
    }
}

