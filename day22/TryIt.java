record Weather(String region, double temperature, int humidity) { }
void main() {
    List<Weather> list = List.of(
            new Weather("서울", 18.5, 45),
            new Weather("부산", 23.1, 60),
            new Weather("대구", 25.4, 38),
            new Weather("제주", 21.7, 72),
            new Weather("강릉", 16.2, 55));

    Predicate<Weather> isWarm = w -> w.temperature() > 20;
    Function<Weather, String> toName = w -> w.region();
    IO.println("서울은 따뜻한가? " + isWarm.test(list.get(0)));
    IO.println("첫 번째 이름: " + toName.apply(list.get(0)));

    List<String> warmNames = new ArrayList<>();
    for (Weather w : list) {
        if (w.temperature() > 20) {
            warmNames.add(w.region());
        }
    }
    Collections.sort(warmNames);
    IO.println("반복문: " + warmNames);

    List<String> warmNames2 = list.stream()
            .filter(w -> w.temperature() > 20)
            .map(w -> w.region())
            .sorted()
            .toList();
    IO.println("스트림: " + warmNames2);

    double average = list.stream()
            .mapToDouble(w -> w.temperature())
            .average()
            .orElse(0.0);
    IO.println("평균 기온: " + average);
    IO.println(list.stream()
            .filter(w -> w.humidity() < 50)
            .map(Weather::region)
            .toList());

    IO.println(list.stream()
            .min(Comparator.comparingDouble(Weather::temperature))
            .map(Weather::region)
            .orElse("없음"));

    IO.println(list.stream()
            .map(w -> w.temperature() * 9 / 5 + 32)
            .toList());

    Optional<Weather> mostHumid = list.stream()
            .max(Comparator.comparingInt(w -> w.humidity()));
    IO.println("가장 습한 곳: " + mostHumid.map(w -> w.region()).orElse("없음"));

    List<String> names = list.stream()
            .map(Weather::region)
            .toList();
    IO.println("전체 이름: " + names);

    long humidCount = list.stream().filter(w -> w.humidity() >=55).count();
    IO.println("습도 55 이상: " + humidCount + "곳");

    list.stream()
            .sorted(Comparator.comparingDouble(Weather::temperature).reversed())
            .forEach(w -> IO.println(w.region() + " " + w.temperature()));
}