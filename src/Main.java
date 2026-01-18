//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite su nombre:");
        String nombre = sc.nextLine();

        System.out.print("Digite su edad: ");
        int edad = sc.nextInt();

        int resultado = edad + 5;

        System.out.println("Hola " + nombre);
        System.out.println("Tu edad en 5 años será: " + resultado);


//        if (edad >= 18) {
//            System.out.println("Eres mayor de edad");
//        }
//        else if (edad >= 13) {
//            System.out.println("Eres un adolecente");
//        }
//        else{
//            System.out.println("Eres un niño");
//        }


//        for (int i = 1; i <= 5; i++) {
//            System.out.println("Número: " + i);
//        }

        //for-each
//        int[] numeros = {10, 20, 30, 40, 50};
//
//        for (int n : numeros) {
//            System.out.println(n);
//        }

          //for vs for-each
//        int[] numeros = {10, 20, 30, 40, 50};
//
//        for (int i = 0; i < numeros.length; i++) {
//            System.out.println(numeros[i]);
//        }





//        int contador = 1;
//
//        while (contador <= 5) {
//            System.out.println("Mensaje número " + contador);
//            contador++;
//        }
//
//        Scanner sc = new Scanner(System.in);
//        String respuesta = "";
//
//        while (!respuesta.equals("salir")) {
//            System.out.print("Escriba 'salir' para terminar: ");
//            respuesta = sc.nextLine();
//        }




//        int opcion = 1;
//
//        switch (opcion) {
//            case 1:
//                System.out.println("Inicio");
//                break;
//            case 2:
//                System.out.println("Configuración");
//                break;
//            case 3:
//                System.out.println("Salir");
//                break;
//            default:
//                System.out.println("Opción inválida");
//        }





//        Scanner sc = new Scanner(System.in);
//
//        int opcion = 0;
//
//        // El while se ejecuta mientras la opción NO sea 3 (Salir)
//        while (opcion != 3) {
//
//            // Menú
//            System.out.println("\n--- MENÚ PRINCIPAL ---");
//            System.out.println("1. Inicio");
//            System.out.println("2. Configuración");
//            System.out.println("3. Salir");
//            System.out.print("Seleccione una opción: ");
//
//            opcion = sc.nextInt();
//
//            // Switch evalúa la opción seleccionada
//            switch (opcion) {
//                case 1:
//                    System.out.println("Inicio");
//                    break;
//
//                case 2:
//                    System.out.println("Configuración");
//                    break;
//
//                case 3:
//                    System.out.println("Salir del sistema...");
//                    break;
//
//                default:
//                    System.out.println("Opción inválida");
//            }
//        }

        //metodo
//        int total = sumar(3, 4);
//        System.out.println(total);
//
//        try {
//            String texto = "abc";
//            int numero = Integer.parseInt(texto);
//            System.out.println(numero);
//        } catch (Exception e) {
//            System.out.println("Error en la conversión");
//        }







    }

    public static int sumar(int a, int b) {
        return a + b;
    }




}
