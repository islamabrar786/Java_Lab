class TemperatureConverter {
    double celsius;

    TemperatureConverter(double c) {
        celsius = c;
    }

    void convert() {
        double fahrenheit = (celsius * 9/5) + 32;
        System.out.println("Temperature in Fahrenheit = " + fahrenheit);
    }

    public static void main(String[] args) {
        TemperatureConverter obj = new TemperatureConverter(37);
        obj.convert();
    }
}