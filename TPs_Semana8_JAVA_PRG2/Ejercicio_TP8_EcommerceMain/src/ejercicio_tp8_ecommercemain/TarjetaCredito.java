/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio_tp8_ecommercemain;

public class TarjetaCredito implements Pagable {
    private String numero;

    public TarjetaCredito(String numero) {
        this.numero = numero;
    }

    public double aplicarDescuento(double total) {
        return total * 0.95; // 5% de descuento
    }

    public boolean procesarPago(double total) {
        // lógica de pago simulada
        return true;
    }

    @Override
    public double calcularTotal() {
        return 0; // si hace falta para Pagable
    }
}
