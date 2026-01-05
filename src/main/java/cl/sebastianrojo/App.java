package cl.sebastianrojo;

import cl.sebastianrojo.model.Inventario;
import cl.sebastianrojo.model.Producto;

public class App {

   public static void main(String[] args) {
      Inventario inventario = new Inventario();
      Producto p1 = new Producto("Laptop", 1500.0, 10);
      Producto p2 = new Producto("Mouse", 25.0, 50);
      inventario.agregarProducto(p1);
      inventario.agregarProducto(p2);
      inventario.mostrarInventario();
      Producto buscado = inventario.buscarProductoPorNombre("Mouse");
      if (buscado != null) {
         buscado.actualizarStock(-5);
         buscado.mostrarProducto();
      }
   }

}