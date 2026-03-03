package tp.task;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    Calculator calculator;

    @BeforeAll
    static void setUpBeforeClass() {
        System.out.println(">>> BeforeAll");
    }

    @AfterAll
    static void tearDownAfterClass() {
        System.out.println(">>> AfterAll");
    }

    @BeforeEach
    void setUp() {
        System.out.println(">>> BeforeEach");
        calculator = new Calculator();
    }

    @AfterEach
    void tearDown() {
        System.out.println(">>> AfterEach");
    }

    @DisplayName("Addition de 2 nombres entiers")
    @Test
    void addsTwoNumbers() {
        Calculator calculator = new Calculator();
        //Given : Initialiser les données
        int a = 5, b = 10;
        //When : calcul l'opération, ce qu'on veut vérifier
        int res = calculator.add(a,b);

        //Then : vérifier le résultat de l'opération
        assertEquals(15, res);

    }

    @DisplayName( "Soustraction de 2 nombres entiers")
    @Test
    void subtractsTwoNumbers() {
        //Given
        int a=5, b=10;
        //When
        int res = calculator.sub(a,b);
        assertEquals(-5, res);
    }

    @DisplayName("Multiplication de 2 nombres entiers")
    @ParameterizedTest(name = " {0} * {1} = {2}")
    @CsvSource({
            "5, 5, 25",
            "3,  -3, -9",
            "100, 0, 0"
    })
    void multipliesTwoNumbers(int a, int b, int expected) {
        //When
        int res = calculator.mult(a, b);

        //Then
        assertEquals(expected, res);
    }

    @Nested
    @DisplayName("Tests de la division")
    class DivisionTests {

        @DisplayName("Division de 2 nombres entiers")
        @Test
        void dividesTwoNumbers() {
            int res = calculator.div(6, 3);
            assertEquals(2, res);
        }

        @DisplayName("Division par zéro lance IllegalArgumentException")
        @Test
        void divideByZeroThrows() {
            assertThrows(IllegalArgumentException.class, () -> calculator.div(1, 0));
        }
    }

    @DisplayName("Test de la multiplication lente")
    @Tag("integration")
    @Tag("slow")
    @Test
    void shouldSlowMultiply(){
        assertEquals(18, calculator.slowMultply(6, 3));
    }
}
