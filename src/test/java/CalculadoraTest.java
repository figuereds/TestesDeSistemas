import org.example.Calculadora;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {

    private Calculadora calculadora; // atributo compartilhado pelos testes

    @BeforeEach
    public void setUp() {
        calculadora = new Calculadora();
        System.out.println("Antes de cada teste...");
    }

    @Test
    public void somarDoisValores() {
        double valorA = 20;
        double valorB = 10;

        double resultado = calculadora.somar(valorA, valorB);

        Assertions.assertEquals(30, resultado);
    }

    @Test
    public void subtrairDoisValores() {
        double valorA = 20;
        double valorB = 10;

        double resultado = calculadora.subtrair(valorA, valorB);

        Assertions.assertEquals(10, resultado);
    }

    @Test
    public void dividirDoisValores() {
        double valorA = 20;
        double valorB = 10;

        double resultado = calculadora.dividir(valorA, valorB);

        Assertions.assertEquals(2, resultado);
    }
}
