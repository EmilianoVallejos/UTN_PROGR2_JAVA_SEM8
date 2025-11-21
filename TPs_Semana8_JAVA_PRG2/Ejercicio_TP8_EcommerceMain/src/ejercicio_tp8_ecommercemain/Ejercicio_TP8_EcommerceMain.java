/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio_tp8_ecommercemain;

/**
 *
 * @author emili
 */
public class Ejercicio_TP8_EcommerceMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        System.out.println(" SISTEMA DE E-COMMERCE ");
        
        Cliente cliente = new Cliente("Paula Gonzalez", "pau@email.com");
        System.out.println(" Cliente creado: " + cliente.getNombre());
        
        Producto laptop = new Producto("Laptop Gamer", 520000.0);
        Producto mouse = new Producto("Mouse Inalambrico", 3000.0);
        Producto teclado = new Producto("Teclado Mecanico", 5000.0);
        
        System.out.println("2. Productos creados:");
        System.out.println("- " + laptop.getNombre() + ": $" + laptop.getPrecio());
        System.out.println("- " + mouse.getNombre() + ": $" + mouse.getPrecio());
        System.out.println("- " + teclado.getNombre() + ": $" + teclado.getPrecio());
        
        Pedido pedido = new Pedido(cliente);
        pedido.agregarProducto(laptop);
        pedido.agregarProducto(mouse);
        pedido.agregarProducto(teclado);
        
        System.out.println("3. Pedido creado:");
        System.out.println("Total del pedido: $" + pedido.calcularTotal());
        System.out.println("Estado inicial: " + pedido.getEstado());
        
        System.out.println("4. Cambiando estado del pedido:");
        pedido.cambiarEstado("PROCESANDO");
        pedido.cambiarEstado("ENVIADO");
        
        System.out.println("5. Procesando pagos:");
        
        TarjetaCredito tarjeta = new TarjetaCredito("1234-5678-9012-3456");

        double totalConDescuento = tarjeta.aplicarDescuento(pedido.calcularTotal());
        System.out.println("Total original: $" + pedido.calcularTotal());
        System.out.println("Total con descuento (5%): $" + totalConDescuento);
        boolean pagoExitoso = tarjeta.procesarPago(totalConDescuento);
        System.out.println("Pago con tarjeta: " + (pagoExitoso ? "APROBADO" : "RECHAZADO"));
        
        System.out.println(" Alternativa con PayPal ");
        
        PayPal paypal = new PayPal("maria@email.com");
        boolean pagoPayPal = paypal.procesarPago(pedido.calcularTotal());
        System.out.println("Pago con PayPal: " + (pagoPayPal ? "APROBADO" : "RECHAZADO"));
        
        System.out.println("6. Demostracion de polimorfismo:");
        
        Pagable[] elementosPagables = {laptop, pedido};
        for (Pagable elemento : elementosPagables) {
            System.out.println("Elemento pagable - Total: $" + elemento.calcularTotal());
        }
        
        System.out.println(" SISTEMA FINALIZADO ");
    }
    }
    

