/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2_tp8_mainexception;

public class ValidacionEdad extends EdadInvalidaException{
    public static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException("La edad " + edad + " no es valida. Debe estar entre 0 y 120.");
        }
    }
    
    public static void main(String[] args) {
        int[] edades = {25, -5, 150, 30};
        
        for (int edad : edades) {
            try {
                validarEdad(edad);
                System.out.println("Edad " + edad + " es valida.");
            } catch (EdadInvalidaException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public ValidacionEdad(String mensaje) {
        super(mensaje);
    }
}