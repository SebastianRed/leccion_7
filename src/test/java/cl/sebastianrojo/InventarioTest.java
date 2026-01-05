package cl.sebastianrojo;

import org.junit.jupiter.api.AfterAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import cl.sebastianrojo.model.Inventario;
import cl.sebastianrojo.model.Producto;

public class InventarioTest {
    
    static Inventario inventario;
    static Producto p1, p2;

    @BeforeAll
    public static void setup() {
        inventario = new Inventario();
        p1 = new Producto("Monitor", 300.0, 5);
        p2 = new Producto("Auriculares", 80.0, 15);
        inventario.agregarProducto(p1);
        inventario.agregarProducto(p2);
        System.out.println("Inicio de pruebas - Inventario");
    }

    @AfterAll
    public static void tearDown() {
        System.out.println("Fin de pruebas - Inventario");
    }

    @Test
    public void testBuscarProductoPorNombre() {
        Producto encontrado = inventario.buscarProductoPorNombre("Monitor");
        assertNotNull(encontrado);
        assertEquals("Monitor", encontrado.getNombre());
    }

    @Test
    public void testBuscarProductoInexistente() {
        Producto noExiste = inventario.buscarProductoPorNombre("Tablet");
        assertNull(noExiste);
    }

    @Test
    public void testAgregarProducto() {
        Producto nuevo = new Producto("Webcam", 100.0, 8);
        inventario.agregarProducto(nuevo);
        Producto encontrado = inventario.buscarProductoPorNombre("Webcam");
        assertEquals("Webcam", encontrado.getNombre());
        assertEquals(8, encontrado.getStock());
    }

}