import java.util.Scanner;

public class GestionBeneficiarios {
    static Scanner leer = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Ingrese la cantidad de beneficiarios: ");
        int cantidad = validarEnteros();

        int[] codigos = new int[cantidad];
        String[] nombres = new String[cantidad];
        int[] edades = new int[cantidad];
        String[] niveles = new String[cantidad];
        String[] ayudas = new String[cantidad];
        String[] opcionesNivel = {"Pobreza", "Pobreza extrema", "Neutral"};

        int opcion = 0;

        while (opcion != 6) {
            menu();
            System.out.print("Ingrese una opcion: ");
            opcion = validarEnteros();

            switch (opcion) {
                case 1:
                    llenarInformacion(codigos, nombres, edades, niveles, ayudas, opcionesNivel);
                    break;
                case 2:
                    buscarBeneficiario(codigos, nombres, edades, niveles, ayudas);
                    break;
                case 3:
                    mostrarTodos(codigos, nombres, edades, niveles, ayudas);
                    break;
                case 4:
                    ordenarPorEdad(codigos, nombres, edades, niveles, ayudas);
                    break;
                case 5:
                    mostrarEstadisticas(niveles, opcionesNivel);
                    break;
                case 6:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
                    break;
            }
        }
    }

    public static void menu() {
        System.out.println("\n1. Llenar informacion");
        System.out.println("2. Buscar beneficiario por codigo");
        System.out.println("3. Ver todos los beneficiarios");
        System.out.println("4. Ordenar por edad (menor a mayor)");
        System.out.println("5. Ver estadisticas por nivel");
        System.out.println("6. Salir");
    }

    public static void llenarInformacion(int[] codigos, String[] nombres, int[] edades, String[] niveles, String[] ayudas, String[] opcionesNivel) {
        for (int i = 0; i < codigos.length; i++) {
            codigos[i] = i + 1;
            System.out.println("\nCodigo: " + codigos[i]);

            System.out.print("Ingrese el nombre: ");
            nombres[i] = leer.nextLine();

            System.out.print("Ingrese la edad: ");
            edades[i] = validarEnteros();

            System.out.println("Seleccione el nivel:");
            for (int j = 0; j < opcionesNivel.length; j++) {
                System.out.println((j + 1) + ". " + opcionesNivel[j]);
            }
            System.out.print("Ingrese una opcion: ");
            int opNivel = validarEnteros();
            while (opNivel < 1 || opNivel > opcionesNivel.length) {
                System.out.print("Opcion invalida, intente de nuevo: ");
                opNivel = validarEnteros();
            }

            niveles[i] = opcionesNivel[opNivel - 1];

            if (niveles[i].equals("Pobreza")) {
                ayudas[i] = "Mercado de 15 dias";
            } else if (niveles[i].equals("Pobreza extrema")) {
                ayudas[i] = "Mercado de 30 dias";
            } else {
                ayudas[i] = "Canasta de huevos y 2 harinas";
            }
        }
    }

    public static void buscarBeneficiario(int[] codigos, String[] nombres, int[] edades, String[] niveles, String[] ayudas) {
        System.out.print("Ingrese el codigo a buscar: ");
        int codigoBuscado = validarEnteros();
        boolean encontrado = false;

        for (int i = 0; i < codigos.length; i++) {
            if (codigos[i] == codigoBuscado) {
                System.out.println("Codigo: " + codigos[i] + " | Nombre: " + nombres[i] +
                        " | Edad: " + edades[i] + " | Nivel: " + niveles[i] + " | Ayuda: " + ayudas[i]);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontro un beneficiario con ese codigo.");
        }
    }

    public static void mostrarTodos(int[] codigos, String[] nombres, int[] edades, String[] niveles, String[] ayudas) {
        System.out.println(" LISTA DE BENEFICIARIOS ");
        for (int i = 0; i < codigos.length; i++) {
            System.out.println("Codigo: " + codigos[i] + " | Nombre: " + nombres[i] +
                    " | Edad: " + edades[i] + " | Nivel: " + niveles[i] + " | Ayuda: " + ayudas[i]);
        }
    }

    public static void ordenarPorEdad(int[] codigos, String[] nombres, int[] edades, String[] niveles, String[] ayudas) {
        for (int i = 0; i < edades.length - 1; i++) {
            for (int j = 0; j < edades.length - 1 - i; j++) {
                if (edades[j] > edades[j + 1]) {
                    int auxEdad = edades[j];
                    edades[j] = edades[j + 1];
                    edades[j + 1] = auxEdad;

                    int auxCod = codigos[j];
                    codigos[j] = codigos[j + 1];
                    codigos[j + 1] = auxCod;

                    String auxNom = nombres[j];
                    nombres[j] = nombres[j + 1];
                    nombres[j + 1] = auxNom;

                    String auxNiv = niveles[j];
                    niveles[j] = niveles[j + 1];
                    niveles[j + 1] = auxNiv;

                    String auxAyu = ayudas[j];
                    ayudas[j] = ayudas[j + 1];
                    ayudas[j + 1] = auxAyu;
                }
            }
        }
        System.out.println("Beneficiarios ordenados por edad de menor a mayor.");
    }  

    public static void mostrarEstadisticas(String[] niveles, String[] opcionesNivel) {
        System.out.println(" ESTADISTICAS ");
        for (int i = 0; i < opcionesNivel.length; i++) {
            int contador = 0;
            for (int j = 0; j < niveles.length; j++) {
                if (niveles[j].equals(opcionesNivel[i])) {
                    contador++;
                }
            }
            System.out.println(opcionesNivel[i] + ": " + contador);
        }
    }

    public static int validarEnteros() {
        while (true) {
            try {
                return Integer.parseInt(leer.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Valor invalido");
                System.out.print("Ingrese de nuevo: ");
            }
        }
    }
}
