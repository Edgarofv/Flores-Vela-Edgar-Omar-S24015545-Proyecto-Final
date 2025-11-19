import java.util.Scanner;

public class ProyectoFinal {
    static String[] nombres = new String[3];
    static int[] claves = new int[3];
    static double[] sueldos = new double[3];
    static int[] horasTrabajadas = new int[3];
    static int contadorTrabajadores = 0; 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\nSISTEMA DE GESTION DE TRABAJADORES");
            System.out.println("_____________________________________________");
            System.out.println("1. Alta de trabajadores");
            System.out.println("2. Consultas generales");
            System.out.println("3. Consultas por clave");
            System.out.println("4. Consultas por nombre");
            System.out.println("5. Salir");
            System.out.println("_____________________________________________");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    altaTrabajadores(sc);
                    break;
                case 2:
                    consultasGenerales();
                    break;
                case 3:
                    consultaPorClave(sc);
                    break;
                case 4:
                    consultaPorNombre(sc);
                    break;
                case 5:
                    System.out.println("Gracias por usar el sistema");
                    break;
                default:
                    System.out.println("Opción no valida. Intente de Nuevo.");
            }
        } while (opcion != 5);

        sc.close();
    }

    public static void altaTrabajadores(Scanner sc) {
        if (contadorTrabajadores >= 3) {
            System.out.println("Se excedió el máximo de trabajadores permitidos.");
            return;
        }

        System.out.println("\nAlta de trabajadores:");
        sc.nextLine(); 
        System.out.print("Nombre: ");
        nombres[contadorTrabajadores] = sc.nextLine(); 

        int clave;
        while (true) {
            System.out.print("Clave del empleado: ");
            try {
                clave = sc.nextInt();
                break; 
            } catch (java.util.InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, ingrese un número entero.");
                sc.next(); 
            }
        }
        claves[contadorTrabajadores] = clave;

        double sueldo;
        while (true) {
            System.out.print("Sueldo: ");
            try {
                sueldo = sc.nextDouble();
                break; 
            } catch (java.util.InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, ingrese un número decimal.");
                sc.next(); 
            }
        }
        sueldos[contadorTrabajadores] = sueldo;

        int horas;
        while (true) {
            System.out.print("Horas trabajadas: ");
            try {
                horas = sc.nextInt();
                break; 
            } catch (java.util.InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, ingrese un número entero.");
                sc.next(); 
            }
        }
        horasTrabajadas[contadorTrabajadores] = horas;

        sc.nextLine(); 
        contadorTrabajadores++;
        System.out.println("Trabajador registrado exitosamente.");
    }

    public static void consultasGenerales() {
        if (contadorTrabajadores == 0) {
            System.out.println("No hay trabajadores registrados.");
            return;
        }

        System.out.println("\nConsulta general de trabajadores:");
        for (int i = 0; i < contadorTrabajadores; i++) {
            System.out.println("Trabajador " + (i + 1) + ":");
            System.out.println("Nombre: " + nombres[i]);
            System.out.println("Clave: " + claves[i]);
            System.out.println("Sueldo: $" + sueldos[i]);
            System.out.println("Horas trabajadas: " + horasTrabajadas[i]);
            System.out.println("-----------------------------------");
        }
    }

    public static void consultaPorClave(Scanner sc) {
        if (contadorTrabajadores == 0) {
            System.out.println("No hay trabajadores registrados.");
            return;
        }

        System.out.print("\nIngrese la clave del trabajador: ");
        int claveBuscada = sc.nextInt();

        for (int i = 0; i < contadorTrabajadores; i++) {
            if (claves[i] == claveBuscada) {
                System.out.println("Trabajador encontrado:");
                System.out.println("Nombre: " + nombres[i]);
                System.out.println("Clave: " + claves[i]);
                System.out.println("Sueldo: $" + sueldos[i]);
                System.out.println("Horas trabajadas: " + horasTrabajadas[i]);
                return;
            }
        }

        System.out.println("No se encontro un trabajador con la clave ingresada.");
    }

    public static void consultaPorNombre(Scanner sc) {
        if (contadorTrabajadores == 0) {
            System.out.println("No hay trabajadores registrados.");
            return;
        }

        System.out.print("\nIngrese el nombre del trabajador: ");
        sc.nextLine(); 
        String nombreBuscado = sc.nextLine(); 

        for (int i = 0; i < contadorTrabajadores; i++) {
            if (nombres[i].equalsIgnoreCase(nombreBuscado)) {
                System.out.println("Trabajador encontrado:");
                System.out.println("Nombre: " + nombres[i]);
                System.out.println("Clave: " + claves[i]);
                System.out.println("Sueldo: $" + sueldos[i]);
                System.out.println("Horas trabajadas: " + horasTrabajadas[i]);
                return;
            }
        }

        System.out.println("No se encontro un trabajador con el nombre ingresado.");
    }
}
