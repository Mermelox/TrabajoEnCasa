package figurasgeometricas;

import java.util.Scanner;

public class PruebaInterfaz {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcion;


        IFigura figura = null;

        do {
            System.out.println("\n--- MENÚ DE FIGURAS ---");
            System.out.println("1. Crear Punto");
            System.out.println("2. Crear Círculo");
            System.out.println("3. Crear Cilindro");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = entrada.nextInt();

            if (opcion >= 1 && opcion <= 3) {
                System.out.print("Ingresa coordenada X: ");
                int x = entrada.nextInt();
                System.out.print("Ingresa coordenada Y: ");
                int y = entrada.nextInt();

                if (opcion == 1) {
                    figura = new Punto(x, y);
                }
                else if (opcion == 2) {
                    System.out.print("Ingresa el radio: ");
                    double radio = entrada.nextDouble();
                    figura = new Circulo(x, y, radio);
                }
                else if (opcion == 3) {
                    System.out.print("Ingresa el radio de la base: ");
                    double radio = entrada.nextDouble();
                    System.out.print("Ingresa la altura: ");
                    double altura = entrada.nextDouble();
                    figura = new Cilindro(x, y, radio, altura);
                }


                System.out.println("\n--- RESULTADOS ---");
                System.out.println("Nombre: " + figura.obtenerNombre());
                System.out.println("Datos: " + figura.toString());
                System.out.println("Área: " + figura.obtenerArea());
                System.out.println("Volumen: " + figura.obtenerVolumen());

            } else if (opcion != 4) {
                System.out.println("Opción incorrecta, intenta de nuevo.");
            }

        } while (opcion != 4);

        System.out.println("Saliendo del programa...");
        entrada.close();
    }
}