import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {

    // Variable para almacenar la instancia de Calculadora
    Calculadora calc;

    // Este método se ejecuta ANTES de cada prueba (@Test)
    @BeforeEach
    void setup() {
        System.out.println("Iniciando prueba...");
        // Creamos una nueva instancia de la calculadora antes de cada prueba
        calc = new Calculadora();
    }

    // Este método se ejecuta DESPUÉS de cada prueba (@Test)
    @AfterEach
    void cleanup() {
        System.out.println("Prueba finalizada!");
    }

    // Prueba unitaria para el método sumar
    @Test
    void testSumar() {
        System.out.println("Ejecutando testSumar...");
        int resultado = calc.sumar(3, 4);
        System.out.println("Resultado: " + resultado);
        assertEquals(7, resultado, "La suma debe ser 7");
    }

    // Prueba unitaria para el método dividir
    @Test
    void testDividir() {
        System.out.println("Ejecutando testDividir...");
        int resultado = calc.dividir(12, 4);
        System.out.println("Resultado: " + resultado);
        assertEquals(3, resultado, "La división debe ser 3");
    }

    // Pruebas unitarias para el método restar
    @Test
    void testRestarPositivos() {
        System.out.println("Ejecutando testRestarPositivos...");
        int resultado = calc.restar(10, 5);
        System.out.println("Esperado: 5, Obtenido: " + resultado);
        assertEquals(5, resultado, "La resta de 10 y 5 debe ser 5");
    }

    @Test
    void testRestarNegativos() {
        System.out.println("Ejecutando testRestarNegativos...");
        int resultado = calc.restar(-10, -5);
        System.out.println("Esperado: -5, Obtenido: " + resultado);
        assertEquals(-5, resultado, "La resta de -10 y -5 debe ser -5");
    }

    // Pruebas unitarias para el método multiplicar
    @Test
    void testMultiplicarPositivos() {
        System.out.println("Ejecutando testMultiplicarPositivos...");
        int resultado = calc.multiplicar(3, 4);
        System.out.println("Esperado: 12, Obtenido: " + resultado);
        assertEquals(12, resultado, "La multiplicación de 3 y 4 debe ser 12");
    }

    @Test
    void testMultiplicarPorCero() {
        System.out.println("Ejecutando testMultiplicarPorCero...");
        int resultado = calc.multiplicar(5, 0);
        System.out.println("Esperado: 0, Obtenido: " + resultado);
        assertEquals(0, resultado, "La multiplicación por cero debe ser 0");
    }

    @Test
    void testMultiplicarNegativos() {
        System.out.println("Ejecutando testMultiplicarNegativos...");
        int resultado = calc.multiplicar(-2, 3);
        System.out.println("Esperado: -6, Obtenido: " + resultado);
        assertEquals(-6, resultado, "La multiplicación de -2 y 3 debe ser -6");
    }

    // Pruebas unitarias para el método porcentaje
    @Test
    void testPorcentajeNormal() {
        System.out.println("Ejecutando testPorcentajeNormal...");
        double resultado = calc.porcentaje(25, 100);
        System.out.println("Esperado: 25.0, Obtenido: " + resultado);
        assertEquals(25.0, resultado, 0.001, "El porcentaje de 25 en 100 debe ser 25.0");
    }

    @Test
    void testPorcentajeTotalCero() {
        System.out.println("Ejecutando testPorcentajeTotalCero...");
        ArithmeticException thrown = assertThrows(
                ArithmeticException.class,
                () -> calc.porcentaje(10, 0),
                "Se esperaba ArithmeticException por división por cero"
        );
        System.out.println("Excepción esperada: " + thrown.getMessage());
        assertEquals("El total no puede ser cero", thrown.getMessage());
    }

    // Pruebas unitarias para el método raizCuadrada
    @Test
    void testRaizCuadradaPositiva() {
        System.out.println("Ejecutando testRaizCuadradaPositiva...");
        double resultado = calc.raizCuadrada(9.0);
        System.out.println("Esperado: 3.0, Obtenido: " + resultado);
        assertEquals(3.0, resultado, 0.001, "La raíz cuadrada de 9.0 debe ser 3.0");
    }

    @Test
    void testRaizCuadradaNegativa() {
        System.out.println("Ejecutando testRaizCuadradaNegativa...");
        IllegalArgumentException thrown = assertThrows(
                IllegalArgumentException.class,
                () -> calc.raizCuadrada(-4.0),
                "Se esperaba IllegalArgumentException para números negativos"
        );
        System.out.println("Excepción esperada: " + thrown.getMessage());
        assertEquals("No se puede calcular raíz cuadrada de números negativos", thrown.getMessage());
    }
}
