package cl.sebastianrojo;

import org.junit.jupiter.api.AfterAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import cl.sebastianrojo.model.Producto;

public class ProductoTest {

    static Producto producto;

    @BeforeAll
    public static void setup() {
        producto = new Producto("Teclado", 45.0, 20);
        System.out.println("Inicio de pruebas - Producto");
    }

    @AfterAll
    public static void tearDown() {
        System.out.println("Fin de pruebas - Producto");
    }

    @Test
    public void testGetNombre() {
        assertEquals("Teclado", producto.getNombre());
    }

    @Test
    public void testActualizarStock() {
        producto.actualizarStock(5); // 20 + 5 = 25
        assertEquals(25, producto.getStock());
    }

    @Test
    public void testSetPrecio() {
        producto.setPrecio(50.0);
        assertEquals(50.0, producto.getPrecio());
        assertNotEquals(45.0, producto.getPrecio());
    }

}