/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2_tp8_mainexception;
import java.util.Scanner;
/**
 *
 * @author emili
 */
public class Ejercicio2_TP8_MainException {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== PARTE 2: EJERCICIOS DE EXCEPCIONES ===");
        
        int opcion;
        do {
            System.out.println("\n--- MENÚ DE EJERCICIOS ---");
            System.out.println("1. Division Segura");
            System.out.println("2. Conversión de Cadena a Numero");
            System.out.println("3. Lectura de Archivo");
            System.out.println("4. Excepcion Personalizada (Edad)");
            System.out.println("5. Try-with-Resources");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            
            try {
                opcion = Integer.parseInt(scanner.nextLine());
                
                switch (opcion) {
                    case 1:
                        ejercicioDivisionSegura(scanner);
                        break;
                    case 2:
                        ejercicioConversionNumero(scanner);
                        break;
                    case 3:
                        ejercicioLecturaArchivo();
                        break;
                    case 4:
                        ejercicioExcepcionPersonalizada(scanner);
                        break;
                    case 5:
                        ejercicioTryWithResources();
                        break;
                    case 0:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción no valida. Intente nuevamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número valido.");
                opcion = -1;
            }
            
        } while (opcion != 0);
        
        scanner.close();
        System.out.println("=== PROGRAMA FINALIZADO ===");
    }
    
    // EJERCICIO 1: División Segura
    public static void ejercicioDivisionSegura(Scanner scanner) {
        System.out.println("\n--- EJERCICIO 1: DIVISION SEGURA ---");
        
        try {
            System.out.print("Ingrese el dividendo: ");
            int dividendo = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Ingrese el divisor: ");
            int divisor = Integer.parseInt(scanner.nextLine());
            
            int resultado = dividendo / divisor;
            System.out.println("Resultado: " + resultado);
            
        } catch (ArithmeticException e) {
            System.out.println("Error: No se puede dividir por cero.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar números enteros validos.");
        }
    }
    
    // EJERCICIO 2: Conversión de Cadena a Número
    public static void ejercicioConversionNumero(Scanner scanner) {
        System.out.println("\n--- EJERCICIO 2: CONVERSIÓN DE CADENA A NuMERO ---");
        
        System.out.print("Ingrese un numero: ");
        String entrada = scanner.nextLine();
        
        try {
            int numero = Integer.parseInt(entrada);
            System.out.println("Numero convertido: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Error: La cadena '" + entrada + "' no es un numero valido.");
        }
    }
    
    // EJERCICIO 3: Lectura de Archivo
    public static void ejercicioLecturaArchivo() {
        System.out.println("\n--- EJERCICIO 3: LECTURA DE ARCHIVO ---");
        
        String nombreArchivo = "archivo.txt";
        
        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(nombreArchivo))) {
            String linea;
            int contador = 0;
            System.out.println("Contenido del archivo:");
            while ((linea = reader.readLine()) != null) {
                contador++;
                System.out.println("Línea " + contador + ": " + linea);
            }
            if (contador == 0) {
                System.out.println("El archivo está vacio.");
            }
        } catch (java.io.FileNotFoundException e) {
            System.out.println("Error: El archivo '" + nombreArchivo + "' no existe.");
            System.out.println("Creando archivo de ejemplo...");
            crearArchivoEjemplo();
        } catch (java.io.IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
    
    // Método auxiliar para crear archivo de ejemplo
    private static void crearArchivoEjemplo() {
        try (java.io.FileWriter writer = new java.io.FileWriter("archivo.txt")) {
            writer.write("Línea 1: Este es un archivo de ejemplo\n");
            writer.write("Línea 2: Creado automaticamente\n");
            writer.write("Línea 3: Para demostrar la lectura de archivos\n");
            System.out.println("Archivo 'archivo.txt' creado exitosamente.");
        } catch (java.io.IOException e) {
            System.out.println("Error al crear el archivo: " + e.getMessage());
        }
    }
    
    // EJERCICIO 4: Excepción Personalizada
    public static void ejercicioExcepcionPersonalizada(Scanner scanner) {
        System.out.println("\n--- EJERCICIO 4: EXCEPCIoN PERSONALIZADA (EDAD) ---");
        
        System.out.print("Ingrese una edad: ");
        try {
            int edad = Integer.parseInt(scanner.nextLine());
            validarEdad(edad);
            System.out.println("Edad " + edad + " es valida.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un numero valido.");
        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    // Método que lanza la excepción personalizada
    public static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0) {
            throw new EdadInvalidaException("La edad no puede ser negativa.");
        } else if (edad > 120) {
            throw new EdadInvalidaException("La edad no puede ser mayor a 120 años.");
        }
    }
    
    // EJERCICIO 5: Try-with-Resources
    public static void ejercicioTryWithResources() {
        System.out.println("\n--- EJERCICIO 5: TRY-WITH-RESOURCES ---");
        
        String nombreArchivo = "datos.txt";
        
        // Primero creamos un archivo de ejemplo si no existe
        try (java.io.FileWriter writer = new java.io.FileWriter(nombreArchivo)) {
            writer.write("Datos para probar try-with-resources\n");
            writer.write("Segunda línea del archivo\n");
            writer.write("Tercera línea del archivo\n");
        } catch (java.io.IOException e) {
            System.out.println("Error al crear archivo: " + e.getMessage());
            return;
        }
        
        // Ahora leemos con try-with-resources
        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(nombreArchivo))) {
            String linea;
            System.out.println("Leyendo archivo con try-with-resources:");
            while ((linea = reader.readLine()) != null) {
                System.out.println(">>> " + linea);
            }
            System.out.println("El archivo se cerró automaticamente.");
        } catch (java.io.IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
       
}
