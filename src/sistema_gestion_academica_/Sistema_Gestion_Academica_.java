/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistema_gestion_academica_;

import java.util.Locale;
import java.util.Scanner;


public class Sistema_Gestion_Academica_ {

    // ===================== ARREGLOS =====================
    // Cada arreglo guarda un dato de todos los estudiantes (maximo 10).
 
    static String[] codigos = new String[10];
    static String[] nombres = new String[10];
    static int[] edades = new int[10];
    static String[] programas = new String[10];
    static int[] numAsignaturas = new int[10];

    // Matriz de notas: cada fila es un estudiante y cada columna es una asignatura.
    // notas[0][2] es la tercera nota del primer estudiante.
    static double[][] notas = new double[10][5];

    // Arreglos donde se guardan los resultados que calculamos de cada estudiante
    static double[] promedios = new double[10];
    static double[] notasMaximas = new double[10];
    static double[] notasMinimas = new double[10];

    // Dice si el estudiante ya tiene notas registradas (true) o todavia no (false)
    static boolean[] conNotas = new boolean[10];

    // Cuenta cuantos estudiantes llevamos registrados.
    // Tambien nos dice en que posicion guardar al siguiente estudiante.
    static int cantidad = 0;

    // El Scanner sirve para leer lo que el usuario escribe por teclado
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Para que los decimales se escriban con punto (3.5) y no con coma
        sc.useLocale(Locale.US);

        int opcion;

        // CICLO DO-WHILE: el menu se muestra una vez y se repite
        // hasta que el usuario elija la opcion 8 (salir).
        do {
            System.out.println("\n===== SISTEMA DE GESTION ACADEMICA =====");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Consultar estudiantes");
            System.out.println("3. Registrar calificaciones");
            System.out.println("4. Calcular promedio academico");
            System.out.println("5. Mostrar aprobados y reprobados");
            System.out.println("6. Buscar estudiante");
            System.out.println("7. Mostrar estadisticas del grupo");
            System.out.println("8. Salir");
            System.out.print("Elija una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); // nextInt deja un "enter" pendiente; esta linea lo limpia

            // SWITCH: segun el numero elegido se llama al metodo que le corresponde
            switch (opcion) {
                case 1:
                    registrarEstudiante();
                    break;
                case 2:
                    consultarEstudiantes();
                    break;
                case 3:
                    registrarCalificaciones();
                    break;
                case 4:
                    calcularPromedio();
                    break;
                case 5:
                    aprobadosReprobados();
                    break;
                case 6:
                    buscarEstudiante();
                    break;
                case 7:
                    estadisticas();
                    break;
                case 8:
                    System.out.println("Hasta luego!");
                    break;
                default:
                    // Si escribe un numero que no esta en el menu
                    System.out.println("Opcion no valida");
            }

        } while (opcion != 8);
    }

    // ===================== 1. REGISTRAR ESTUDIANTE =====================
    static void registrarEstudiante() {
        // CONDICIONAL: si ya hay 10 estudiantes, los arreglos estan llenos
        if (cantidad == 10) {
            System.out.println("Ya no caben mas estudiantes.");
            return; // sale del metodo sin registrar nada
        }

        System.out.print("Codigo: ");
        String codigo = sc.nextLine();

        // PROCESO: revisar que el codigo no este repetido.
        // Recorremos todos los estudiantes registrados y comparamos sus codigos.
        for (int i = 0; i < cantidad; i++) {
            if (codigos[i].equals(codigo)) {
                System.out.println("Ese codigo ya existe.");
                return;
            }
        }

        // Si el codigo es nuevo, lo guardamos en la siguiente posicion libre.
        // Esa posicion es el valor de "cantidad" (si hay 2 estudiantes, el nuevo va en la 2).
        codigos[cantidad] = codigo;

        System.out.print("Nombre completo: ");
        nombres[cantidad] = sc.nextLine();

        System.out.print("Edad: ");
        edades[cantidad] = sc.nextInt();
        sc.nextLine();

        System.out.print("Programa academico: ");
        programas[cantidad] = sc.nextLine();

        System.out.print("Numero de asignaturas (maximo 5): ");
        numAsignaturas[cantidad] = sc.nextInt();
        sc.nextLine();

        // VALIDACION: la matriz solo tiene 5 columnas, asi que el numero debe estar entre 1 y 5
        if (numAsignaturas[cantidad] < 1 || numAsignaturas[cantidad] > 5) {
            System.out.println("Numero no valido, se dejo en 1 asignatura.");
            numAsignaturas[cantidad] = 1;
        }

        conNotas[cantidad] = false; // recien registrado, todavia no tiene notas
        cantidad++;                 // ahora hay un estudiante mas
        System.out.println("Estudiante registrado.");
    }

    // ===================== 2. CONSULTAR ESTUDIANTES =====================
    static void consultarEstudiantes() {
        if (cantidad == 0) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        // PROCESO: recorrer todos los estudiantes y mostrar los datos de cada uno
        for (int i = 0; i < cantidad; i++) {
            mostrarUno(i);
        }
    }

    // Muestra los datos del estudiante que esta en la posicion i.
    // Se usa en la opcion 2 (todos) y en la opcion 6 (uno solo).
    static void mostrarUno(int i) {
        System.out.println("\nCodigo: " + codigos[i]);
        System.out.println("Nombre: " + nombres[i]);
        System.out.println("Edad: " + edades[i]);
        System.out.println("Programa: " + programas[i]);
        System.out.println("Asignaturas: " + numAsignaturas[i]);
        // Solo mostramos el promedio si ya tiene notas; si no, un aviso
        if (conNotas[i]) {
            System.out.printf("Promedio: %.2f\n", promedios[i]); // %.2f = 2 decimales
        } else {
            System.out.println("Promedio: aun sin notas");
        }
    }

    // ===================== 3. REGISTRAR CALIFICACIONES =====================
    static void registrarCalificaciones() {
        System.out.print("Codigo del estudiante: ");
        String codigo = sc.nextLine();

        // PROCESO: buscar la posicion del estudiante.
        // Empezamos con pos = -1 que significa "no encontrado". Si el codigo
        // coincide con alguno, guardamos la posicion donde lo encontramos.
        int pos = -1;
        for (int i = 0; i < cantidad; i++) {
            if (codigos[i].equals(codigo)) {
                pos = i;
            }
        }

        // Si pos sigue en -1, ningun codigo coincidio
        if (pos == -1) {
            System.out.println("Estudiante no encontrado.");
            return;
        }

        // Variables para ir calculando mientras se ingresan las notas
        double suma = 0;   // acumula todas las notas para sacar el promedio
        double mayor = 0;  // empieza en 0 (la nota mas baja posible) para encontrar la mayor
        double menor = 5;  // empieza en 5 (la nota mas alta posible) para encontrar la menor

        // CICLO FOR: se pide una nota por cada asignatura del estudiante
        for (int j = 0; j < numAsignaturas[pos]; j++) {
            double nota;

            // CICLO DO-WHILE: repite la pregunta mientras la nota este fuera de 0 a 5
            do {
                System.out.print("Nota " + (j + 1) + " (0 a 5): ");
                nota = sc.nextDouble();
                if (nota < 0 || nota > 5) {
                    System.out.println("La nota debe estar entre 0 y 5.");
                }
            } while (nota < 0 || nota > 5);

            // Guardamos la nota en la fila del estudiante (pos) y la columna de la asignatura (j)
            notas[pos][j] = nota;

            // Sumamos la nota al acumulador
            suma = suma + nota;

            // Si esta nota es mayor que la mayor que llevamos, ahora ella es la mayor
            if (nota > mayor) {
                mayor = nota;
            }
            // Si esta nota es menor que la menor que llevamos, ahora ella es la menor
            if (nota < menor) {
                menor = nota;
            }
        }
        sc.nextLine(); // limpia el "enter" que deja nextDouble

        // PROCESO: guardar los resultados.
        // Promedio = suma de las notas dividida entre cuantas notas son.
        promedios[pos] = suma / numAsignaturas[pos];
        notasMaximas[pos] = mayor;
        notasMinimas[pos] = menor;
        conNotas[pos] = true; // ahora si tiene notas

        System.out.println("Notas guardadas.");
    }

    // ===================== 4. CALCULAR PROMEDIO ACADEMICO =====================
    // El promedio, la nota maxima y la minima ya se calcularon al registrar las notas
    // (opcion 3). Aqui solo se muestran.
    static void calcularPromedio() {
        boolean hayNotas = false; // sirve para saber si al menos un estudiante tiene notas

        for (int i = 0; i < cantidad; i++) {
            if (conNotas[i]) { // solo mostramos a los que ya tienen notas
                hayNotas = true;
                System.out.println("\n" + nombres[i]);
                System.out.printf("Promedio: %.2f\n", promedios[i]);
                System.out.println("Nota maxima: " + notasMaximas[i]);
                System.out.println("Nota minima: " + notasMinimas[i]);
            }
        }

        // Si despues de recorrer a todos nadie tenia notas, avisamos
        if (!hayNotas) {
            System.out.println("Todavia no hay notas registradas.");
        }
    }

    // ===================== 5. APROBADOS Y REPROBADOS =====================
    // Se aprueba con un promedio de 3.0 o mas.
    static void aprobadosReprobados() {
        int aprobados = 0;   // contador de aprobados
        int reprobados = 0;  // contador de reprobados

        // Primer recorrido: mostrar y contar los aprobados
        System.out.println("\n--- APROBADOS ---");
        for (int i = 0; i < cantidad; i++) {
            if (conNotas[i] && promedios[i] >= 3.0) {
                System.out.printf("%s - %.2f\n", nombres[i], promedios[i]);
                aprobados++; // suma 1 al contador
            }
        }

        // Segundo recorrido: mostrar y contar los reprobados
        System.out.println("\n--- REPROBADOS ---");
        for (int i = 0; i < cantidad; i++) {
            if (conNotas[i] && promedios[i] < 3.0) {
                System.out.printf("%s - %.2f\n", nombres[i], promedios[i]);
                reprobados++;
            }
        }

        System.out.println("\nTotal aprobados: " + aprobados);
        System.out.println("Total reprobados: " + reprobados);
    }

    // ===================== 6. BUSCAR ESTUDIANTE =====================
    static void buscarEstudiante() {
        System.out.print("Codigo a buscar: ");
        String codigo = sc.nextLine();

        boolean encontrado = false; // cambia a true si encontramos el codigo

        // PROCESO: recorrer los estudiantes comparando codigos
        for (int i = 0; i < cantidad; i++) {
            if (codigos[i].equals(codigo)) {
                mostrarUno(i); // reutilizamos el metodo que muestra los datos
                encontrado = true;
            }
        }

        // Si termino el recorrido y nunca lo encontro
        if (!encontrado) {
            System.out.println("No existe ese estudiante.");
        }
    }

    // ===================== 7. ESTADISTICAS DEL GRUPO =====================
    static void estadisticas() {
        System.out.println("Total de estudiantes: " + cantidad);

        double suma = 0;     // suma de los promedios de todos los estudiantes con notas
        int contador = 0;    // cuantos estudiantes con notas hay
        int posMayor = -1;   // posicion del estudiante con el mejor promedio (-1 = ninguno aun)
        int posMenor = -1;   // posicion del estudiante con el peor promedio

        for (int i = 0; i < cantidad; i++) {
            if (conNotas[i]) {
                suma = suma + promedios[i]; // acumulamos el promedio de este estudiante
                contador++;

                // MAYOR: si es el primero que revisamos (posMayor == -1) o su promedio
                // es mejor que el del mayor actual, el se convierte en el nuevo mayor
                if (posMayor == -1 || promedios[i] > promedios[posMayor]) {
                    posMayor = i;
                }
                // MENOR: lo mismo pero buscando el promedio mas bajo
                if (posMenor == -1 || promedios[i] < promedios[posMenor]) {
                    posMenor = i;
                }
            }
        }

        if (contador == 0) {
            System.out.println("No hay notas para calcular estadisticas.");
        } else {
            // Promedio del grupo = suma de los promedios dividida entre cuantos son
            System.out.printf("Promedio del grupo: %.2f\n", suma / contador);
            System.out.printf("Mayor promedio: %s (%.2f)\n", nombres[posMayor], promedios[posMayor]);
            System.out.printf("Menor promedio: %s (%.2f)\n", nombres[posMenor], promedios[posMenor]);
        }
    }
}
