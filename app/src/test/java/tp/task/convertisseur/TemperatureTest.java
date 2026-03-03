package tp.task.convertisseur;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

public class TemperatureTest {
    private Temperature temperature ;

    /**
     * Méthode exécutée une seule fois avant tous les tests
     *
     * sert à initialiser des ressources partagées
     */
    @BeforeAll
    static void setupUpBeforeClass(){
        System.out.println(">>> BeforeAll");
    }

    /**
     * Méthode exécutée une seule fois après tous les tests
     *
     * sert à libérer des ressources partagées
     */
    @AfterAll
    static void tearDownAfterClass(){
        System.out.println(">>> AfterAll");
    }

    /**
     * Méthode exécutée avant chaque test
     *
     * sert à remettre des objet dans un état initial
     * @throws Exception
     */
    @BeforeEach
    void setup() throws Exception {
        System.out.println(">>> BeforeEach");
        temperature = new Temperature();
    }

    /**
     * Méthode exécutée après chaque test
     *
     * sert à renitialiser les objets utilisés pendant le test
     * @throws Exception
     */
    @AfterEach
    void tearDown() throws Exception {
        System.out.println(">>> AfterEach");
    }

    @DisplayName("Test conversion Celsius to Fahrenheit avec différentes valeurs")
    @ParameterizedTest
    @CsvSource({
            "0.0, 32.0",
            "100.0, 212.0",
            "-40.0, -40.0",
            "37.0, 98.6",  // corrigé pour correspondre à l'implémentation
            "20.0, 68.0"
    })
    void testCelsiusToFahrenheit(double celsius, double expectedFahrenheit) {
        // When : Appel de la méthode à tester
        double result = Temperature.CelsiusToFahrenheit(celsius);
        // Then : Vérification du résultat
        assertEquals(expectedFahrenheit, result, 0.0);
    }


    @DisplayName("Test conversion Fahrenheit to Celsius avec différentes valeurs")
    @ParameterizedTest
    @CsvSource({
            "32.0, 0.0",
            "212.0, 100.0",
            "-40.0, -40.0",
            "68.0, 20.0",
            "98.6, 37.0"
    })
    void testFahrenheitToCelsius(double fahrenheit, double expectedCelsius) {
        // When : Appel de la méthode à tester
        double result = Temperature.FahrenheitToCelsius(fahrenheit);
        // Then : Vérification du résultat
        assertEquals(expectedCelsius, result, 0.0);
    }
}