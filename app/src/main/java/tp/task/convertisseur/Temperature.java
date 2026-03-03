package tp.task.convertisseur;

public class Temperature {
    /**
     * @param degreCelsius valeur en degrés Celsius
     * @return valeur en degrés Fahrenheit arrondie au dixième
     */
    public static double CelsiusToFahrenheit(double degreCelsius) {
        double f = degreCelsius * 9.0 / 5.0 + 32.0;
        return Math.round(f * 10.0) / 10.0;
    }

    /**
     * @param fahrenheit valeur en degrés Fahrenheit
     * @return valeur en degrés Celsius arrondie au dixième
     */
    public static double FahrenheitToCelsius(double fahrenheit) {
        double c = (fahrenheit - 32.0) * 5.0 / 9.0;
        return Math.round(c * 10.0) / 10.0;
    }
}
