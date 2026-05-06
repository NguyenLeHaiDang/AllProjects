public class TemperatureConverter {

    static String celsiusToFahrenheit(double c) {
        double f = c * 9 / 5 + 32;
        String warning = getCelsiusWarning(c);
        return "Input: " + c + "°C → Converted: " + f + "°F | Warning: " + warning;
    }

    static String fahrenheitToCelsius(double f) {
        double c = (f - 32) * 5 / 9;
        String warning = getFahrenheitWarning(f);
        return "Input: " + f + "°F → Converted: " + c + "°C | Warning: " + warning;
    }

    static String getCelsiusWarning(double c) {
        if (c <= 0) return "Freezing point reached!";
        if (c >= 100) return "Boiling point reached!";
        if (c < -50 || c > 150) return "Extreme temperature warning!";
        return "None";
    }

    static String getFahrenheitWarning(double f) {
        if (f <= 32) return "Freezing point reached!";
        if (f >= 212) return "Boiling point reached!";
        if (f < -58 || f > 302) return "Extreme temperature warning!";
        return "None";
    }

    public static void main(String[] args) {
        System.out.println(celsiusToFahrenheit(0));
        System.out.println(fahrenheitToCelsius(212));
        System.out.println(fahrenheitToCelsius(-9999));
    }
}
