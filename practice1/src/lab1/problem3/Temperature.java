package lab1.problem3;

public class Temperature {

    private double temperature;
    private char scale;

    // Default constructor → 0 Celsius
    public Temperature() {
        temperature = 0;
        scale = 'C';
    }

    // Constructor with scale only
    public Temperature(char letter) {
        temperature = 0;
        setScale(letter);
    }

    // Constructor with temperature only
    public Temperature(double temp) {
        temperature = temp;
        scale = 'C';
    }

    // Constructor with both fields
    public Temperature(double temp, char letter) {
        temperature = temp;
        setScale(letter);
    }

    // Convert to Celsius WITHOUT changing the object
    public double getCelsius() {
        if (scale == 'C') {
            return temperature;
        } else {
            return 5 * (temperature - 32) / 9;
        }
    }

    // Convert to Fahrenheit WITHOUT changing the object
    public double getFahrenheit() {
        if (scale == 'F') {
            return temperature;
        } else {
            return (9 * temperature / 5) + 32;
        }
    }

    // Setter for scale with validation
    public void setScale(char letter) {
        letter = Character.toUpperCase(letter);

        if (letter == 'C' || letter == 'F') {
            scale = letter;
        } else {
            scale = 'C'; // default if invalid
        }
    }

    // Setter for temperature
    public void setTemperature(double temp) {
        temperature = temp;
    }

    // Setter for both
    public void setBoth(double temp, char letter) {
        temperature = temp;
        setScale(letter);
    }

    // Getter for scale
    public char getScale() {
        return scale;
    }
}
