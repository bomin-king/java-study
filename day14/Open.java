class Weather {
    String region;
    double temperature;
    int humidity;
}

void main() {
    Weather seoul = new Weather();
    seoul.region = "서울";
    seoul.temperature = 3.5;
    seoul.humidity = 500;
    IO.println(seoul.region + " 습도 " + seoul.humidity + "%");
}
