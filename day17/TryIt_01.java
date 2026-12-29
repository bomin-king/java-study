record Weather (String region, double temperature, int humidity) {
}

interface WeatherSource {
    Weather fetch(String region);

    default String report(String region) {
        Weather w = fetch(region);
        return w.region() + " " + w.temperature() + "℃, 습도 " + w.humidity() + "%";
    }

    default boolean isFreezing(String region) {
        return fetch(region).temperature() < 0;
    }
}

class FixedWeatherSource implements WeatherSource {
    @Override
    public Weather fetch(String region) {
        return new Weather(region, 20.0, 50);
    }
}

class RandomWeatherSource implements WeatherSource {
    private final Random random = new Random();

    @Override
    public Weather fetch(String region) {
        double temperature = random.nextInt(-10, 36);
        int humidity = random.nextInt (20, 91);
        return new Weather(region, temperature, humidity);
    }
}
class WinterWeatherSource implements WeatherSource {
    @Override
    public Weather fetch(String region) {
        if (region.equals("제주")) {
            return new Weather(region, 8.0, 65);
        }
        return new Weather(region, -3.0, 40);
    }
}

void printAll(WeatherSource source) {
    String[] regions = {"서울", "부산", "제주"};
    for (String region : regions) {
        IO.println(" " + source.report(region));
    }
}

void main() {
    WeatherSource source = new FixedWeatherSource();
    IO.println("고정 값:");
    printAll(source);

    source = new RandomWeatherSource();
    IO.println("무작위 값");
    printAll(source);

    source = new WinterWeatherSource();
    IO.println("겨울 값: ");
    printAll(source);

    IO.println("고정: " + new FixedWeatherSource().isFreezing("서울"));
    IO.println("무작위: " + new RandomWeatherSource().isFreezing("서울"));
    IO.println("겨울: " + new WinterWeatherSource().isFreezing("서울"));
}