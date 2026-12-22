class Weather {
    String region;
    double temperature;
    int humidity;
}

void main() {
    Weather seoul = new Weather();
    seoul.region = "서울";
    seoul.temperature = 3.5;
    seoul.humidity = 45;

    Weather busan = new Weather();
    busan.region = "부산";
    busan.temperature = 9.5;
    busan.humidity = 60;

    Weather jeju = new Weather();
    jeju.region = "제주";
    jeju.temperature = 12.1;
    jeju.humidity = 70;

    IO.println(seoul.region + ": " + seoul.temperature + "℃, 습도 " + seoul.humidity + "%");

    Weather[] all = {seoul, busan, jeju};
    Weather warmest = all[0];
    for (Weather w : all) {
        if (w.temperature > warmest.temperature) {
            warmest = w;
        }
    }
    IO.println("가장 따뜻한 곳: " + warmest.region + " (" + warmest.temperature + "℃)");

    seoul.temperature = 4.0;
        IO.println("서울 기온 수정: " + seoul.temperature + "℃");
}