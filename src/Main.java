import java.util.Scanner;

public class Main {

    public static void menu() {
        System.out.println("\n--- GESTIÓN DE LLAMADAS A RUTINAS ---");
        System.out.println("1. Llamar rutina (push)");
        System.out.println("2. Retornar rutina (pop)");
        System.out.println("3. Ver rutina actual (peek)");
        System.out.println("4. Mostrar pila");
        System.out.println("5. Salir");
        System.out.print("Seleccione opción: ");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Pila pila = new Pila();
        int opcion;

        do {
            menu();
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre de la rutina: ");
                    String nombre = sc.nextLine();
                    System.out.print("Tipo de retorno: ");
                    String tipo = sc.nextLine();
                    pila.push(nombre, tipo);
                    break;

                case 2:
                    System.out.println("Retornando: " + pila.pop());
                    break;

                case 3:
                    System.out.println("Rutina actual: " + pila.peek());
                    break;

                case 4:
                    pila.mostrar();
                    break;

                case 5:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 5);

        sc.close();
    }
}
