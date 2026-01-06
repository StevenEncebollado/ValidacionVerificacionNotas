import org.example.CalculoNotas;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import static org.junit.jupiter.api.Assertions.*;
import java.util.stream.Stream;

class CalculoNotasTest {

    @BeforeEach
    void IniciarTest() {
        System.out.println("Iniciando prueba unitaria...");
    }

    @AfterEach
    void TerminarTest() {
        System.out.println("Finalizando prueba.");
    }

    // PRUEBA 1
    @Test
    @DisplayName("Probando el promedio con notas enteras.")
    void TestPromedioNotasEnteras() {

        double[] notas = {10.0, 8.0, 9.0};
        double valorEsperado = 9.0;
        double valorReal = CalculoNotas.promedio(notas);

        assertNotNull(valorReal);
        assertEquals(valorEsperado, valorReal, 0.01);
    }

    // PRUEBA 2
    @Test
    @DisplayName("Probando el promedio con una sola nota.")
    void TestPromedioUnicoElemento() {

        double[] notas = {7.5};
        double valorEsperado = 7.5;
        double valorReal = CalculoNotas.promedio(notas);

        assertEquals(valorEsperado, valorReal, 0.01);
    }

    // PRUEBA 3: Parametrizada
    @ParameterizedTest(name = "Caso {index}: Calculando promedio")
    @MethodSource("listaNotasVariadas")
    void ParameterizedTestPromedioVariado(double[] notas, double esperado) {
        double valorReal = CalculoNotas.promedio(notas);

        assertEquals(esperado, valorReal, 0.01);
    }

    private static Stream<Arguments> listaNotasVariadas() {
        return Stream.of(
                Arguments.of(new double[]{5.0, 5.0, 5.0}, 5.0),    // Iguales
                Arguments.of(new double[]{10.0, 20.0, 30.0}, 20.0) // Progresión
        );
    }

    // PRUEBA 4: Parametrizada
    @ParameterizedTest(name = "Caso Decimales {index}")
    @MethodSource("listaNotasDecimales")
    void ParameterizedTestPromedioDecimales(double[] notas, double esperado) {

        double valorReal = CalculoNotas.promedio(notas);

        assertEquals(esperado, valorReal, 0.001);
    }

    private static Stream<Arguments> listaNotasDecimales() {
        return Stream.of(
                Arguments.of(new double[]{1.5, 2.5}, 2.0),
                Arguments.of(new double[]{3.33, 3.33, 3.33}, 3.33)
        );
    }
}