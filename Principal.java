/**
 * Programación Orientada a Objetos
 * Ejercicio 5 - Polimorfismo - Procesos
 * Clase: Principal
 * Descripción: Punto de entrada de la aplicación.Muestra menús, lee opciones y presenta los Strings
 *              devueltos por el Controlador/Planificador.
 * Fecha de creación: 03/10/2025
 * Última modificación: 03/10/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
    private static final Scanner sc = new Scanner(System.in);
    private static final ControladorProcesos ctrl = new ControladorProcesos();

    public static void main(String[] args) {
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("Simulador de Procesos");
            System.out.println("1) Crear CPU (sumar)");
            System.out.println("2) Crear IO (abrir programa)");
            System.out.println("3) Crear Daemon (cargar shaders)");
            System.out.println("4) Ejecutar uno");
            System.out.println("5) Ejecutar una ronda");
            System.out.println("6) Mostrar estado");
            System.out.println("7) Eliminar proceso por PID");
            System.out.println("8) Buscar proceso por PID");
            System.out.println("0) Salir");
            System.out.print("Elige una opción: ");

            // si la entrada no es un entero, repetir
            if (!sc.hasNextInt()) {
                System.out.println("Ingresa un número válido.\n");
                sc.nextLine(); // limpia entrada inválida
                continue;
            }

            opcion = sc.nextInt();
            sc.nextLine(); // limpia el salto de línea

            if (opcion == 1) { // Crear CPU
                crearCPUDesdeInput();

            } else if (opcion == 2) { // Crear IO
                crearIODesdeInput();

            } else if (opcion == 3) { // Crear Daemon
                crearDaemonDesdeInput();

            } else if (opcion == 4) { // Ejecutar uno
                System.out.println(ctrl.ejecutarUno());
                System.out.println();

            } else if (opcion == 5) { // Ejecutar una ronda
                ctrl.ejecutarRonda().forEach(System.out::println);
                System.out.println();

            } else if (opcion == 6) { // Mostrar estado
                System.out.println(ctrl.estadoActual());
                System.out.println();

            } else if (opcion == 7) { // Eliminar por PID
                int pid = leerEnteroSeguro("PID a eliminar: ");
                System.out.println(ctrl.eliminarProceso(pid));
                System.out.println();

            } else if (opcion == 8) { // Buscar por PID
                int pid = leerEnteroSeguro("PID a buscar: ");
                System.out.println(ctrl.buscarProceso(pid));
                System.out.println();

            } else if (opcion == 0) { // Salir
                System.out.println("Saliendo...");

            } else {
                System.out.println("Opción inválida.\n");
            }
        }

        System.out.println("Fin del simulador.");
    }


    private static int leerEnteroSeguro(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) { // mientras no sea un entero
            System.out.print("Ingresa un número válido: ");
            sc.next(); // descarta lo inválido
        }
        int v = sc.nextInt();
        sc.nextLine(); // limpia salto
        return v;
    }

    private static String leerLinea(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }



    private static void crearCPUDesdeInput() {
        String nombre = leerLinea("Nombre del proceso CPU: ");
        int n = leerEnteroSeguro("Cantidad de operandos: ");

      List<Integer> ops = new ArrayList<>(); // Crea una lista vacía de enteros donde guardaremos los operandos que el usuario ingrese.
for (int i = 0; i < n; i++) {                 // Repite 'n' veces para pedir cada operando (desde i = 0 hasta i = n-1)
    ops.add(leerEnteroSeguro("Operando[" + i + "]: "));  // Pide un número entero al usuario con un mensaje que indica el índice y lo agrega a la lista 'ops'.
}


        int lote = Math.max(1, leerEnteroSeguro("Lote por ejecución (mín 1): "));
        System.out.println(ctrl.crearCPU(nombre, ops, lote));
        System.out.println();
    }

    private static void crearIODesdeInput() {
        String nombre = leerLinea("Nombre del proceso IO: ");
        String ruta = leerLinea("Ruta/nombre del programa: ");
        int espera = Math.max(1, leerEnteroSeguro("Tiempo de espera inicial (mín 1): "));
        int maxRetrys = Math.max(0, leerEnteroSeguro("Máx. reintentos (>=0): "));

        System.out.println(ctrl.crearIO(nombre, ruta, espera, maxRetrys));
        System.out.println();
    }

    private static void crearDaemonDesdeInput() {
        String nombre = leerLinea("Nombre del daemon: ");
        String servicio = leerLinea("Servicio (ej. ShaderLoader): ");
        int intervalo = Math.max(1, leerEnteroSeguro("Intervalo de trabajo (mín 1): "));
        int n = leerEnteroSeguro("Cantidad de shaders: ");

        List<String> rutas = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            rutas.add(leerLinea("Shader[" + i + "] (ruta/id): "));
        }

        System.out.println(ctrl.crearDaemon(nombre, servicio, intervalo, rutas));
        System.out.println();
    }
}
