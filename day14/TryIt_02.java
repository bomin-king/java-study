class App {
    void main() {
        Thermometer outdoor = new Thermometer("마당", 3.5);
        IO.println(outdoor);

        boolean ok = outdoor.update(5.0);
        IO.println("5.0으로 바꾸기: " + ok + " → " + outdoor.celsius() + "℃");

        ok = outdoor.update(999.0);
        IO.println("999.0 으로 바꾸기: " + ok + " → " + outdoor.celsius() + "℃");

        IO.println("화씨로는 " + outdoor.fahrenheit() + "℉");
        IO.println("25℃ 는 " + Thermometer.toFahrenheit(25.0) + "℉");

        //outdoor.celsius = 999.0;

        Thermometer broken = new Thermometer("고장", 999.0);
        IO.println(broken);
    }
}

class Thermometer {
    private final String name;
    private double celsius;

    Thermometer(String name, double celsius) {
        this.name = name;
        if (!update(celsius)) {
            this.celsius = 0.0;
        }
    }

    double celsius() {
        return celsius;
    }
    boolean update(double value) {
        if (value < -90.0 || value > 60.0) {
            return false;
        }
        this.celsius = value;
        return true;
    }

    double fahrenheit() {
        return toFahrenheit(celsius);
    }

    static double toFahrenheit(double c) {
        return c * 9 / 5 + 32;
    }

    @Override
    public String toString() {
        return name + "온도계: " + celsius + "℃";
    }
}