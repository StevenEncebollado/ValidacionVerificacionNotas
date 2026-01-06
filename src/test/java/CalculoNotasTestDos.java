import org.example.CalculoNotas;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import static org.junit.jupiter.api.Assertions.*;
import java.util.stream.Stream;

class CalculoNotasTestDos {

    @BeforeEach
    void IniciarTest() {
        System.out.println("Iniciando prueba...");
    }

    @AfterEach
    void TerminarTest() {
        System.out.println("Finalizando prueba.");
    }

    // --- EJERCICIO 5: Pruebas Normales ---

    @Test
    @DisplayName("Prueba estandar con notas normales")
    void TestPromedioNormal() {
        double[] notas = {10.0, 8.0, 9.0};
        assertEquals(9.0, CalculoNotas.promedio(notas), 0.01);
    }

    @Test
    @DisplayName("Prueba con un solo valor")
    void TestPromedioUnico() {
        double[] notas = {7.5};
        assertEquals(7.5, CalculoNotas.promedio(notas), 0.01);
    }

    @ParameterizedTest
    @MethodSource("listaNotas")
    void TestParametrizado(double[] notas, double esperado) {
        assertEquals(esperado, CalculoNotas.promedio(notas), 0.01);
    }

    private static Stream<Arguments> listaNotas() {
        return Stream.of(
                Arguments.of(new double[]{5.0, 5.0}, 5.0),
                Arguments.of(new double[]{10.0, 20.0}, 15.0)
        );
    }

    @ParameterizedTest
    @MethodSource("listaDecimales")
    void TestDecimales(double[] notas, double esperado) {
        assertEquals(esperado, CalculoNotas.promedio(notas), 0.001);
    }

    private static Stream<Arguments> listaDecimales() {
        return Stream.of(
                Arguments.of(new double[]{1.5, 2.5}, 2.0),
                Arguments.of(new double[]{3.3, 3.3}, 3.3)
        );
    }

    // EJERCICIO 6: Nuevas pruebas para validar la corrección

    @Test
    @DisplayName("Prueba arreglo vacio devuelve 0")
    void TestVacio() {
        double[] notas = {};
        // Ahora debe dar 0.0 en vez de error NaN
        assertEquals(0.0, CalculoNotas.promedio(notas));
    }

    @Test
    @DisplayName("Prueba nulo devuelve 0")
    void TestNulo() {
        double[] notas = null;
        // Ahora debe dar 0.0 en vez de caerse
        assertEquals(0.0, CalculoNotas.promedio(notas));
    }
}