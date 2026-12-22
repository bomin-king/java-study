record Weather (String region, double temperature, int humidity) {
}

void main() {
    Weather seoul = new Weather("서울", 3.5, 45);
    Weather busan = new Weather("부산", 9.5, 60);
    Weather jeju = new Weather("제주", 12.1, 70);


    IO.println(seoul.region() + ": " + seoul.temperature() + "℃, 습도 " + seoul.humidity() + "%");

    IO.println(seoul);

    Weather[] all = {seoul, busan, jeju};
    Weather warmest = all[0];
    for (Weather w : all) {
        if (w.temperature() > warmest.temperature()) {
            warmest = w;
        }
    }
    IO.println("가장 따뜻한 곳: " + warmest.region() + " (" + warmest.temperature() + "℃)");

    Weather again = new Weather("서울", 3.5, 45);
    IO.println("내용이 같은가? " + seoul.equals(again));

    Weather updated = new Weather(seoul.region(), 4.0, seoul.humidity());
    IO.println(updated);
}