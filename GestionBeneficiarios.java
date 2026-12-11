import java.util.Scanner;

public class GestionBeneficiarios {
    static Scanner leer = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println(" SISTEMA DE GESTIÓN DE BENEFICIARIOS Y AYUDAS ");
        System.out.print("Ingrese la cantidad de beneficiarios a registrar: ");
        int cantidad = validarEnterosPositivos();

        // Vectores paralelos para datos básicos
        int[] codigos = new int[cantidad];
        String[] nombres = new String[cantidad];
        int[] edades = new int[cantidad];
        String[] niveles = new String[cantidad];
        String[] ayudas = new String[cantidad];
        String[] opcionesNivel = {"Pobreza", "Pobreza extrema", "Neutral"};

        int[][] entregas = new int[cantidad][3];

        boolean datosRegistrados = false;
        int opcion = 0;

        while (opcion != 8) {
            menu();
            System.out.print("Ingrese una opcion: ");
            opcion = validarEnteros();

            switch (opcion) {
                case 1:
                    llenarInformacion(codigos, nombres, edades, niveles, ayudas, opcionesNivel);
                    datosRegistrados = true;
                    break;
                case 2:
                    if (verificarRegistro(datosRegistrados)) {
                        buscarBeneficiario(codigos, nombres, edades, niveles, ayudas);
                    }
                    break;
                case 3:
                    if (verificarRegistro(datosRegistrados)) {
                        mostrarTodos(codigos, nombres, edades, niveles, ayudas);
                    }
                    break;
                case 4:
                    if (verificarRegistro(datosRegistrados)) {
                        ordenarPorEdad(codigos, nombres, edades, niveles, ayudas, entregas);
                    }
                    break;
                case 5:
                    if (verificarRegistro(datosRegistrados)) {
                        mostrarEstadisticas(niveles, opcionesNivel);
                    }
                    break;
                case 6:
                    if (verificarRegistro(datosRegistrados)) {
                        registrarEntregaMensual(codigos, nombres, entregas);
                    }
                    break;
                case 7:
                    if (verificarRegistro(datosRegistrados)) {
                        mostrarReporteEntregas(codigos, nombres, entregas);
                    }
                    break;
                case 8:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion no valida. Intente nuevamente.");
                    break;
            }
        }
    }

    public static void menu() {
        System.out.println("\n  MENÚ PRINCIPAL ");
        System.out.println("1. Llenar informacion de beneficiarios");
        System.out.println("2. Buscar beneficiario por codigo");
        System.out.println("3. Ver todos los beneficiarios");
        System.out.println("4. Ordenar por edad (menor a mayor)");
        System.out.println("5. Ver estadisticas por nivel socioeconomico");
        System.out.println("6. Registrar entrega de ayuda por mes");
        System.out.println("7. Ver reporte trimestral de entregas");
        System.out.println("8. Salir");
    }

    public static boolean verificarRegistro(boolean datosRegistrados) {
        if (!datosRegistrados) {
            System.out.println("Aviso: Primero debe llenar la informacion en la opcion 1.");
            return false;
        }
        return true;
    }

    public static void llenarInformacion(int[] codigos, String[] nombres, int[] edades, String[] niveles, String[] ayudas, String[] opcionesNivel) {
        for (int i = 0; i < codigos.length; i++) {
            codigos[i] = i + 1;
            System.out.println("\n--- Registro Beneficiario Codigo: " + codigos[i] + " ---");

            System.out.print("Ingrese el nombre: ");
            nombres[i] = leer.nextLine().trim();
            while (nombres[i].isEmpty()) {
                System.out.print("El nombre no puede estar vacio. Ingrese el nombre: ");
                nombres[i] = leer.nextLine().trim();
            }

            System.out.print("Ingrese la edad: ");
            edades[i] = validarEnterosPositivos();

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
        System.out.println("\nInformacion registrada con exito.");
    }

    public static void buscarBeneficiario(int[] codigos, String[] nombres, int[] edades, String[] niveles, String[] ayudas) {
        System.out.print("Ingrese el codigo a buscar: ");
        int codigoBuscado = validarEnteros();
        boolean encontrado = false;

        for (int i = 0; i < codigos.length; i++) {
            if (codigos[i] == codigoBuscado) {
                System.out.println("Codigo: " + codigos[i] + " | Nombre: " + nombres[i]
                        + " | Edad: " + edades[i] + " | Nivel: " + niveles[i] + " | Ayuda: " + ayudas[i]);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontro un beneficiario con ese codigo.");
        }
    }

    public static void mostrarTodos(int[] codigos, String[] nombres, int[] edades, String[] niveles, String[] ayudas) {
        System.out.println("\n=== LISTA DE BENEFICIARIOS ===");
        for (int i = 0; i < codigos.length; i++) {
            System.out.println("Codigo: " + codigos[i] + " | Nombre: " + nombres[i]
                    + " | Edad: " + edades[i] + " | Nivel: " + niveles[i] + " | Ayuda: " + ayudas[i]);
        }
    }

    public static void ordenarPorEdad(int[] codigos, String[] nombres, int[] edades, String[] niveles, String[] ayudas, int[][] entregas) {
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

                    // Intercambiar también la fila correspondiente en la matriz
                    int[] auxFila = entregas[j];
                    entregas[j] = entregas[j + 1];
                    entregas[j + 1] = auxFila;
                }
            }
        }
        System.out.println("Beneficiarios ordenados por edad de menor a mayor.");
    }

    public static void mostrarEstadisticas(String[] niveles, String[] opcionesNivel) {
        System.out.println("\n=== ESTADISTICAS POR NIVEL ===");
        for (int i = 0; i < opcionesNivel.length; i++) {
            int contador = 0;
            for (int j = 0; j < niveles.length; j++) {
                if (niveles[j].equals(opcionesNivel[i])) {
                    contador++;
                }
            }
            System.out.println(opcionesNivel[i] + ": " + contador + " beneficiario(s)");
        }
    }

    public static void registrarEntregaMensual(int[] codigos, String[] nombres, int[][] entregas) {
        System.out.print("Ingrese el codigo del beneficiario: ");
        int cod = validarEnteros();
        int indice = -1;

        for (int i = 0; i < codigos.length; i++) {
            if (codigos[i] == cod) {
                indice = i;
                break;
            }
        }

        if (indice == -1) {
            System.out.println("Beneficiario no encontrado.");
            return;
        }

        System.out.print("Seleccione el mes de entrega (1, 2 o 3): ");
        int mes = validarEnteros();
        while (mes < 1 || mes > 3) {
            System.out.print("Mes invalido. Ingrese 1, 2 o 3: ");
            mes = validarEnteros();
        }

        entregas[indice][mes - 1] = 1;
        System.out.println("Entrega del Mes " + mes + " registrada para " + nombres[indice] + ".");
    }

    public static void mostrarReporteEntregas(int[] codigos, String[] nombres, int[][] entregas) {
        System.out.println("\n=== REPORTE TRIMESTRAL DE ENTREGAS ===");
        System.out.println("Cod\tNombre\t\tMes 1\tMes 2\tMes 3\tTotal");
        for (int i = 0; i < entregas.length; i++) {
            int totalBeneficiario = 0;
            System.out.print(codigos[i] + "\t" + nombres[i] + "\t\t");
            for (int j = 0; j < entregas[i].length; j++) {
                String estado = (entregas[i][j] == 1) ? "SI" : "NO";
                System.out.print(estado + "\t");
                totalBeneficiario += entregas[i][j];
            }
            System.out.println(totalBeneficiario + "/3");
        }
    }

    public static int validarEnteros() {
        while (true) {
            try {
                return Integer.parseInt(leer.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Valor invalido.");
                System.out.print("Ingrese de nuevo: ");
            }
        }
    }

    public static int validarEnterosPositivos() {
        int num = validarEnteros();
        while (num <= 0) {
            System.out.print("Debe ingresar un numero mayor a 0: ");
            num = validarEnteros();
        }
        return num;
    }
}
