package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Perros coreanos 🌭");
        System.out.println("1. Perro lobo: Salchicha ranchera doble y papas picantes --> 20000");
        System.out.println("2. Perro Hermafrodita: Triple tocineta y salchicha XL --> 30000");
        System.out.println("3. Perro Marinero: Salchicha De Langosta -->40000");
        System.out.println("4. Perro montañero: platanitos y mayonesa de aguardiente --> 25000");
        System.out.println("5. Perro Caleño: Salchicha con salsa de chontaduro --> 20000");
        System.out.println("6. Perro Barranquillero: butifarra y suero costeño -->18000");
        System.out.println("7. Perro Venezolano: Salchicha empanizada con harina PAN --> 10000");
        System.out.println("8. Perro Infiel: Carne mixta con salsa  picante --> 5000 ");
        System.out.println("9. Perro vegetariano: Salchicha de carve con salsa soya --> 30000");
        System.out.println("10. Perro africano: Chorizo y morcilla --> 12000");
        System.out.println("11. TERMINAR ORDEN");

        Scanner leerOrden=new Scanner(System.in);
        Integer opcion =0;
        while (opcion != 11){
            System.out.println("Bienvenido a perritos coreanos 🏯");
            System.out.println("Registro de pedidos: ");
            System.out.println("Que perro deseas ordenar: ");
            opcion=leerOrden.nextInt();
            System.out.println("cuantos perros deseas: ");
            Integer cantidadPerros=leerOrden.nextInt();

            // Evaluando el pedido
            System.out.println("Su perro elegido fue..."+opcion);
            System.out.println("La cantidad de perros fue: "+cantidadPerros);

        }







    }
}