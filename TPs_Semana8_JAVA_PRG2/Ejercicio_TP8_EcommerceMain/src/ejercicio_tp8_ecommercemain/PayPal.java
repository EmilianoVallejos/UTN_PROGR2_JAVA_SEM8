/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_tp8_ecommercemain;

public class PayPal implements Pagable {
    private String email;

    public PayPal(String email) {
        this.email = email;
    }

    public boolean procesarPago(double total) {
        // lógica de pago simulada
        return true;
    }

    @Override
    public double calcularTotal() {
        return 0; // si hace falta para la interfaz Pagable
    }
}
